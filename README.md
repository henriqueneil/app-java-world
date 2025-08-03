# World Application

## Project Description
This application provides a RESTful API for managing country data, including states and languages. It allows creating, retrieving, and searching for country information through various endpoints.

## Technologies & Frameworks
- Java 17
- Spring Boot
- Spring Data JPA
- MapStruct (for object mapping)
- Lombok (for reducing boilerplate code)
- JUnit 5 & Mockito (for testing)
- Gradle/Maven (for dependency management)

## Project Structure

### Model
Contains domain entities representing the core business objects:
- `Country`: Represents country data with properties like code, name, etc.
- `State`: Represents states or provinces within countries
- `Language`: Represents languages spoken in countries

### Repository
Contains Spring Data JPA repositories for database operations:
- `CountryRepository`: Handles database operations for countries

### Service
Contains business logic layer:
- `CountryService`: Manages operations related to countries, including fetching, creating, and searching

### Mapping
Contains mapper classes for object transformations:
- `CountryMapper`: Converts between entity and DTO objects using MapStruct

### Controller
RESTful API endpoints for interacting with the application:

#### Country Controller
- `GET /api/countries` - Retrieves all countries with optional filtering
- `GET /api/countries/{code}` - Retrieves a specific country by its code
- `POST /api/countries` - Creates a new country
- `POST /api/countries/bulk-load` - Performs an initial bulk load of country data from a JSON file
- `GET /api/countries/{code}/states` - List all states for a specific country

### Exceptions
Custom exception classes:
- `NotFoundException`: Thrown when a requested resource doesn't exist
- `ValidationException`: Thrown when input validation fails

### Utils
Utility classes:
- `WorldFileUtils`: Handles file operations, including JSON parsing

## Getting Started
1. Clone the repository
2. Build the project using Maven/Gradle
3. Run the application using `./mvnw spring-boot:run` or `./gradlew bootRun`
4. Access the API at `http://localhost:8080/world-app/api/v1`

## Testing
The application includes comprehensive unit tests for all service methods, with mocked dependencies to ensure proper isolation.