<!-- Use this file to provide workspace-specific custom instructions to Copilot. For more details, visit https://code.visualstudio.com/docs/copilot/copilot-customization#_use-a-githubcopilotinstructionsmd-file -->

# Spring Boot Project Instructions

This is a Java Spring Boot project with the following characteristics:

## Project Structure
- **Framework**: Spring Boot 3.2.0
- **Build Tool**: Maven
- **Java Version**: 17
- **Database**: H2 (in-memory for development)
- **Dependencies**: Spring Web, Spring Data JPA, H2 Database

## Code Style Guidelines
- Use standard Java naming conventions
- Follow Spring Boot best practices
- Use dependency injection via constructor injection when possible
- Keep controllers lightweight - business logic should be in service classes
- Use proper REST API conventions (GET, POST, PUT, DELETE)

## Development Guidelines
- Place REST controllers in `controller` package
- Place business logic in `service` package
- Place data models in `model` or `entity` package
- Use `@RestController` for REST endpoints
- Use `@Service` for business logic components
- Use `@Repository` for data access layer

## Testing
- Write unit tests for service classes
- Write integration tests for controllers
- Use `@SpringBootTest` for integration tests
- Use `@WebMvcTest` for controller tests
