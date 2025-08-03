package com.universalbackend.compiler.core.compilation;

import com.universalbackend.compiler.core.generator.GeneratedServiceCode;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.tools.*;
import java.io.*;
import java.net.URI;
import java.nio.file.*;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Dynamic Compilation Service
 * 
 * This service takes generated Java code and compiles it dynamically
 * using the Java Compiler API. This is ADVANCED stuff that shows:
 * 
 * - Runtime compilation capabilities
 * - In-memory class loading
 * - Dynamic JAR creation
 * - Maven integration for dependency management
 * - Parallel compilation for performance
 */
@Service
@Slf4j
public class DynamicCompilationService {
    
    private final ExecutorService compilationExecutor;
    private final JavaCompiler compiler;
    
    public DynamicCompilationService() {
        this.compilationExecutor = Executors.newCachedThreadPool();
        this.compiler = ToolProvider.getSystemJavaCompiler();
        
        if (compiler == null) {
            throw new RuntimeException("Java Compiler not available. Make sure you're running on JDK, not JRE");
        }
    }
    
    /**
     * Compile generated service code asynchronously
     * 
     * @param generatedCode The generated service code
     * @return CompletableFuture with compilation result
     */
    public CompletableFuture<CompilationResult> compileServiceAsync(GeneratedServiceCode generatedCode) {
        return CompletableFuture.supplyAsync(() -> {
            try {
                return compileService(generatedCode);
            } catch (Exception e) {
                log.error("❌ Async compilation failed for service: {}", generatedCode.getServiceName(), e);
                return CompilationResult.failure(e.getMessage());
            }
        }, compilationExecutor);
    }
    
    /**
     * Compile generated service code synchronously
     * 
     * @param generatedCode The generated service code
     * @return Compilation result
     */
    public CompilationResult compileService(GeneratedServiceCode generatedCode) {
        log.info("🔨 Starting compilation for service: {}", generatedCode.getServiceName());
        
        try {
            // Create temporary directory for compilation
            Path tempDir = createTempDirectory(generatedCode.getServiceName());
            
            // Write generated code to files
            writeGeneratedCodeToFiles(generatedCode, tempDir);
            
            // Create pom.xml for dependency management
            createPomXml(generatedCode, tempDir);
            
            // Resolve dependencies using Maven
            resolveDependencies(tempDir);
            
            // Compile Java source files
            CompilationResult result = compileJavaFiles(tempDir, generatedCode);
            
            if (result.isSuccess()) {
                // Create JAR file
                Path jarFile = createJarFile(tempDir, generatedCode);
                result.setJarFilePath(jarFile.toString());
                
                log.info("✅ Successfully compiled service: {} -> {}", 
                        generatedCode.getServiceName(), jarFile);
            }
            
            return result;
            
        } catch (Exception e) {
            log.error("❌ Compilation failed for service: {}", generatedCode.getServiceName(), e);
            return CompilationResult.failure("Compilation error: " + e.getMessage());
        }
    }
    
    /**
     * Hot-compile single class for runtime updates
     * 
     * @param className The class name
     * @param sourceCode The Java source code
     * @return Compiled class bytes
     */
    public CompilationResult hotCompileClass(String className, String sourceCode) {
        log.info("🔥 Hot-compiling class: {}", className);
        
        try {
            // Create in-memory file manager
            InMemoryJavaFileManager fileManager = new InMemoryJavaFileManager(
                    compiler.getStandardFileManager(null, null, null));
            
            // Create source file object
            JavaFileObject sourceFile = new InMemoryJavaFileObject(className, sourceCode);
            
            // Compilation options
            List<String> options = Arrays.asList(
                    "-cp", System.getProperty("java.class.path")
            );
            
            // Compile
            JavaCompiler.CompilationTask task = compiler.getTask(
                    null, fileManager, null, options, null, Arrays.asList(sourceFile));
            
            boolean success = task.call();
            
            if (success) {
                byte[] classBytes = fileManager.getCompiledClass(className);
                log.info("✅ Hot-compilation successful for: {}", className);
                return CompilationResult.success("Hot compilation successful")
                        .withCompiledBytes(classBytes);
            } else {
                return CompilationResult.failure("Hot compilation failed");
            }
            
        } catch (Exception e) {
            log.error("❌ Hot-compilation failed for class: {}", className, e);
            return CompilationResult.failure("Hot compilation error: " + e.getMessage());
        }
    }
    
    private Path createTempDirectory(String serviceName) throws IOException {
        Path tempDir = Files.createTempDirectory("universal-backend-" + serviceName);
        tempDir.toFile().deleteOnExit();
        return tempDir;
    }
    
    private void writeGeneratedCodeToFiles(GeneratedServiceCode generatedCode, Path baseDir) throws IOException {
        String packagePath = generatedCode.getPackageName().replace('.', '/');
        
        // Create package directories
        Path sourceDir = baseDir.resolve("src/main/java").resolve(packagePath);
        Files.createDirectories(sourceDir);
        
        // Write entity classes
        if (generatedCode.getEntities() != null) {
            Path entityDir = sourceDir.resolve("entity");
            Files.createDirectories(entityDir);
            
            for (var entity : generatedCode.getEntities()) {
                writeTypeSpecToFile(entity, entityDir);
            }
        }
        
        // Write repository interfaces
        if (generatedCode.getRepositories() != null) {
            Path repoDir = sourceDir.resolve("repository");
            Files.createDirectories(repoDir);
            
            for (var repo : generatedCode.getRepositories()) {
                writeTypeSpecToFile(repo, repoDir);
            }
        }
        
        // Write service classes
        if (generatedCode.getServices() != null) {
            Path serviceDir = sourceDir.resolve("service");
            Files.createDirectories(serviceDir);
            
            for (var service : generatedCode.getServices()) {
                writeTypeSpecToFile(service, serviceDir);
            }
        }
        
        // Write controller classes
        if (generatedCode.getControllers() != null) {
            Path controllerDir = sourceDir.resolve("controller");
            Files.createDirectories(controllerDir);
            
            for (var controller : generatedCode.getControllers()) {
                writeTypeSpecToFile(controller, controllerDir);
            }
        }
        
        // Write main application class
        if (generatedCode.getMainApplication() != null) {
            writeTypeSpecToFile(generatedCode.getMainApplication(), sourceDir);
        }
        
        // Write configuration classes
        if (generatedCode.getConfigurations() != null) {
            Path configDir = sourceDir.resolve("config");
            Files.createDirectories(configDir);
            
            for (var config : generatedCode.getConfigurations()) {
                writeTypeSpecToFile(config, configDir);
            }
        }
    }
    
    private void writeTypeSpecToFile(com.squareup.javapoet.TypeSpec typeSpec, Path directory) throws IOException {
        // Create JavaFile and write to disk
        com.squareup.javapoet.JavaFile javaFile = com.squareup.javapoet.JavaFile.builder("", typeSpec).build();
        
        Path filePath = directory.resolve(typeSpec.name + ".java");
        try (Writer writer = Files.newBufferedWriter(filePath)) {
            javaFile.writeTo(writer);
        }
    }
    
    private void createPomXml(GeneratedServiceCode generatedCode, Path baseDir) throws IOException {
        String pomContent = generatePomXml(generatedCode);
        Files.write(baseDir.resolve("pom.xml"), pomContent.getBytes());
    }
    
    private String generatePomXml(GeneratedServiceCode generatedCode) {
        return String.format("""
                <?xml version="1.0" encoding="UTF-8"?>
                <project xmlns="http://maven.apache.org/POM/4.0.0">
                    <modelVersion>4.0.0</modelVersion>
                    <groupId>com.generated</groupId>
                    <artifactId>%s</artifactId>
                    <version>1.0.0</version>
                    <packaging>jar</packaging>
                    
                    <parent>
                        <groupId>org.springframework.boot</groupId>
                        <artifactId>spring-boot-starter-parent</artifactId>
                        <version>3.2.0</version>
                    </parent>
                    
                    <properties>
                        <java.version>17</java.version>
                    </properties>
                    
                    <dependencies>
                        <dependency>
                            <groupId>org.springframework.boot</groupId>
                            <artifactId>spring-boot-starter-web</artifactId>
                        </dependency>
                        <dependency>
                            <groupId>org.springframework.boot</groupId>
                            <artifactId>spring-boot-starter-data-jpa</artifactId>
                        </dependency>
                        <dependency>
                            <groupId>com.h2database</groupId>
                            <artifactId>h2</artifactId>
                        </dependency>
                    </dependencies>
                    
                    <build>
                        <plugins>
                            <plugin>
                                <groupId>org.springframework.boot</groupId>
                                <artifactId>spring-boot-maven-plugin</artifactId>
                            </plugin>
                        </plugins>
                    </build>
                </project>
                """, generatedCode.getServiceName().toLowerCase());
    }
    
    private void resolveDependencies(Path projectDir) throws IOException, InterruptedException {
        log.info("📦 Resolving Maven dependencies...");
        
        ProcessBuilder pb = new ProcessBuilder("mvn", "dependency:resolve")
                .directory(projectDir.toFile())
                .redirectErrorStream(true);
        
        Process process = pb.start();
        int exitCode = process.waitFor();
        
        if (exitCode != 0) {
            log.warn("⚠️ Maven dependency resolution returned exit code: {}", exitCode);
        }
    }
    
    private CompilationResult compileJavaFiles(Path projectDir, GeneratedServiceCode generatedCode) throws IOException {
        log.info("🔨 Compiling Java files...");
        
        // Find all Java files
        List<Path> javaFiles = Files.walk(projectDir)
                .filter(path -> path.toString().endsWith(".java"))
                .toList();
        
        if (javaFiles.isEmpty()) {
            return CompilationResult.failure("No Java files found to compile");
        }
        
        // Get standard file manager
        StandardJavaFileManager fileManager = compiler.getStandardFileManager(null, null, null);
        
        // Convert paths to JavaFileObjects
        Iterable<? extends JavaFileObject> compilationUnits = 
                fileManager.getJavaFileObjectsFromPaths(javaFiles);
        
        // Set compilation options
        List<String> options = Arrays.asList(
                "-cp", buildClasspath(projectDir),
                "-d", projectDir.resolve("target/classes").toString()
        );
        
        // Create output directory
        Files.createDirectories(projectDir.resolve("target/classes"));
        
        // Compile
        DiagnosticCollector<JavaFileObject> diagnostics = new DiagnosticCollector<>();
        JavaCompiler.CompilationTask task = compiler.getTask(
                null, fileManager, diagnostics, options, null, compilationUnits);
        
        boolean success = task.call();
        
        // Process diagnostics
        List<String> errors = new ArrayList<>();
        List<String> warnings = new ArrayList<>();
        
        for (Diagnostic<? extends JavaFileObject> diagnostic : diagnostics.getDiagnostics()) {
            String message = String.format("%s: Line %d - %s",
                    diagnostic.getKind(),
                    diagnostic.getLineNumber(),
                    diagnostic.getMessage(null));
            
            if (diagnostic.getKind() == Diagnostic.Kind.ERROR) {
                errors.add(message);
            } else if (diagnostic.getKind() == Diagnostic.Kind.WARNING) {
                warnings.add(message);
            }
        }
        
        if (success) {
            log.info("✅ Compilation successful with {} warnings", warnings.size());
            return CompilationResult.success("Compilation successful")
                    .withWarnings(warnings);
        } else {
            log.error("❌ Compilation failed with {} errors", errors.size());
            return CompilationResult.failure("Compilation failed")
                    .withErrors(errors);
        }
    }
    
    private String buildClasspath(Path projectDir) {
        // In a real implementation, you'd extract this from Maven dependencies
        return System.getProperty("java.class.path");
    }
    
    private Path createJarFile(Path projectDir, GeneratedServiceCode generatedCode) throws IOException {
        log.info("📦 Creating JAR file...");
        
        Path classesDir = projectDir.resolve("target/classes");
        Path jarFile = projectDir.resolve("target/" + generatedCode.getServiceName() + ".jar");
        
        // Create JAR using Java's built-in utilities
        // In a real implementation, you'd use Maven or Gradle for this
        ProcessBuilder pb = new ProcessBuilder("jar", "cf", jarFile.toString(), "-C", classesDir.toString(), ".")
                .redirectErrorStream(true);
        
        try {
            Process process = pb.start();
            int exitCode = process.waitFor();
            
            if (exitCode == 0) {
                log.info("✅ JAR created successfully: {}", jarFile);
                return jarFile;
            } else {
                throw new IOException("JAR creation failed with exit code: " + exitCode);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IOException("JAR creation interrupted", e);
        }
    }
}

/**
 * In-memory Java file manager for hot compilation
 */
class InMemoryJavaFileManager extends ForwardingJavaFileManager<StandardJavaFileManager> {
    private final Map<String, InMemoryCompiledClass> compiledClasses = new HashMap<>();
    
    protected InMemoryJavaFileManager(StandardJavaFileManager fileManager) {
        super(fileManager);
    }
    
    @Override
    public JavaFileObject getJavaFileForOutput(Location location, String className,
                                             JavaFileObject.Kind kind, FileObject sibling) {
        InMemoryCompiledClass compiledClass = new InMemoryCompiledClass(className);
        compiledClasses.put(className, compiledClass);
        return compiledClass;
    }
    
    public byte[] getCompiledClass(String className) {
        InMemoryCompiledClass compiledClass = compiledClasses.get(className);
        return compiledClass != null ? compiledClass.getBytes() : null;
    }
}

/**
 * In-memory Java file object for source code
 */
class InMemoryJavaFileObject extends SimpleJavaFileObject {
    private final String sourceCode;
    
    public InMemoryJavaFileObject(String className, String sourceCode) {
        super(URI.create("string:///" + className.replace('.', '/') + Kind.SOURCE.extension), Kind.SOURCE);
        this.sourceCode = sourceCode;
    }
    
    @Override
    public CharSequence getCharContent(boolean ignoreEncodingErrors) {
        return sourceCode;
    }
}

/**
 * In-memory compiled class storage
 */
class InMemoryCompiledClass extends SimpleJavaFileObject {
    private final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
    
    public InMemoryCompiledClass(String className) {
        super(URI.create("bytes:///" + className.replace('.', '/') + Kind.CLASS.extension), Kind.CLASS);
    }
    
    @Override
    public OutputStream openOutputStream() {
        return outputStream;
    }
    
    public byte[] getBytes() {
        return outputStream.toByteArray();
    }
}
