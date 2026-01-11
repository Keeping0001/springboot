# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Repository Overview

This is a Spring Boot learning repository organized as a progressive tutorial series. Each module (`springboot_XX_<topic>`) is an independent Maven project demonstrating specific Spring Boot concepts, from basic web applications to full-stack SSMP (Spring + Spring MVC + MyBatis Plus) implementations.

**Technology Stack:**
- Spring Boot 2.6.13
- Java 1.8
- Maven 3.x
- MyBatis/MyBatis Plus for ORM
- Druid for connection pooling
- MySQL for database
- Lombok for boilerplate reduction

## Common Commands

### Building and Running

Each module is independent. Navigate to the specific module directory first:

```bash
# Build a module
cd springboot_XX_<name>
mvn clean package

# Run the application
mvn spring-boot:run

# Or run the compiled JAR
java -jar target/springboot_XX_<name>-0.0.1-SNAPSHOT.jar
```

### Testing

```bash
# Run all tests in a module
cd springboot_XX_<name>
mvn test

# Run a specific test class
mvn test -Dtest=BookServiceTestCase

# Run a specific test method
mvn test -Dtest=BookServiceTestCase#testGetById
```

### Dependency Management

```bash
# Install dependencies
mvn clean install

# View dependency tree
mvn dependency:tree

# Update Spring Boot version (edit pom.xml property)
# <spring-boot.version>2.6.13</spring-boot.version>
```

## Architecture & Code Structure

### Module Progression

Modules are designed as a learning path:
1. `springboot_01_01/02_quickstart` - Basic web controllers and REST endpoints
2. `springboot_02_base_configuration` - Configuration basics
3. `springboot_03_yml` - YAML configuration with complex data structures
4. `springboot_04_junit` - Testing integration
5. `springboot_05_mybatis` - MyBatis SQL mapping
6. `springboot_06_mybatis_plus` - MyBatis Plus ORM
7. `springboot_07_druid` - Druid connection pooling
8. `springboot_08_ssmp` - Complete full-stack CRUD application

### Standard Module Structure

```
springboot_XX_<name>/
├── src/main/java/com/example/
│   ├── <Name>Application.java        # Main @SpringBootApplication class
│   ├── controller/                   # REST controllers (@RestController)
│   ├── service/                      # Business logic
│   │   ├── impl/                     # Service implementations
│   │   └── <Service>.java            # Service interfaces
│   ├── dao/                          # Data access (@Mapper interfaces)
│   ├── domin/                        # Entity/domain models (note: "domin" spelling)
│   └── config/                       # Configuration classes (@Configuration)
└── src/main/resources/
    ├── application.yml               # Main configuration file
    └── static/                       # Static web resources
```

### Layered Architecture (SSMP Pattern)

The codebase follows a standard layered architecture:

1. **Controller Layer** - HTTP request handling, REST endpoints
   - Annotations: `@RestController`, `@RequestMapping`, `@GetMapping`, etc.
   - Returns JSON responses or views

2. **Service Layer** - Business logic and orchestration
   - Interface-based design for flexibility
   - Implementations in `service/impl/` package
   - Annotations: `@Service`, `@Autowired`

3. **DAO Layer** - Database access using MyBatis/MyBatis Plus
   - Mapper interfaces with `@Mapper` annotation
   - MyBatis: SQL via annotations (`@Select`, `@Insert`, etc.)
   - MyBatis Plus: Extends `BaseMapper<T>` for built-in CRUD

4. **Domain/Entity Layer** - Data models
   - POJOs with Lombok annotations (`@Data`, `@Getter`, `@Setter`)
   - Map to database tables (MyBatis Plus uses conventions)

### Database Configuration Pattern

Database modules (05-08) use this configuration structure in `application.yml`:

```yaml
spring:
  datasource:
    driver-class-name: com.mysql.cj.jdbc.Driver  # or Druid driver
    url: jdbc:mysql://localhost:3306/<db_name>?serverTimezone=UTC
    username: root
    password: root

mybatis-plus:
  configuration:
    log-impl: org.apache.ibatis.logging.stdout.StdOutImpl  # SQL logging
```

### Key Patterns and Conventions

**Dependency Injection:**
- Constructor injection preferred for required dependencies
- Field injection with `@Autowired` commonly used in examples

**MyBatis Plus Conventions:**
- Entity class name maps to table name (e.g., `Book` → `book`)
- Field names map to column names using camelCase to snake_case
- ID fields use `@TableId` for primary key mapping

**Testing Pattern:**
- Test classes suffixed with `TestCase` or `Tests`
- Use `@SpringBootTest` for integration tests
- Use `@Autowired` to inject dependencies in tests

**Main Application Class:**
- Located at package root: `com.example.<Name>Application`
- Annotated with `@SpringBootApplication`
- Contains `main()` method with `SpringApplication.run()`

## Module-Specific Notes

### springboot_01_01_quickstart
- Uses Jetty server instead of Tomcat (Tomcat excluded in pom.xml)
- Demonstrates basic REST controller patterns

### springboot_03_yml
- Shows complex YAML configurations with nested objects and arrays
- Good reference for configuration binding patterns

### springboot_05_mybatis
- Uses annotation-based SQL queries (`@Select`, `@Insert`, etc.)
- Shows traditional MyBatis mapper pattern

### springboot_06_mybatis_plus
- Extends `BaseMapper<T>` for automatic CRUD operations
- No need to write basic SQL queries

### springboot_07_druid
- Demonstrates Druid connection pool configuration
- Includes `druid-spring-boot-starter` for autoconfiguration

### springboot_08_ssmp
- Most complete example with full CRUD operations
- Combines Druid + MyBatis Plus + service layer
- Multiple test cases for DAO and service layers
- Runs on port 80 by default

## Important Considerations

**Database Setup:**
- Modules 05-08 require MySQL running locally on port 3306
- Default credentials: root/root
- Database name varies by module (check `application.yml`)
- Create database and tables before running applications

**Port Conflicts:**
- Most modules run on port 8080
- Module 08 (SSMP) runs on port 80
- Check `application.yml` for server.port configuration

**Independent Modules:**
- No parent POM or module aggregation
- Each module is completely standalone
- No inter-module dependencies
- Build and run each separately

**Code Comments:**
- Many comments and documentation are in Chinese
- Code structure and patterns follow Spring Boot best practices

## Troubleshooting

**Connection Issues:**
- Verify MySQL is running: `mysql -u root -p`
- Check database exists: `SHOW DATABASES;`
- Verify connection details in `application.yml`

**Build Failures:**
- Ensure Java 1.8 is installed: `java -version`
- Clean build: `mvn clean install`
- Check Maven version: `mvn -version` (requires 3.x)

**Test Failures:**
- Database modules require running MySQL instance
- Check test database configuration
- Verify test data exists in database
