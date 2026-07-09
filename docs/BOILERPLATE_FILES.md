# Boilerplate Files - Ready to Copy

This document contains all the core boilerplate files needed to set up a new project based on ifg-swift-api architecture.

---

## 📄 File 1: build.gradle

```groovy
plugins {
	id 'java'
	id 'jacoco'
	id 'org.springframework.boot' version '4.0.3'
	id 'io.spring.dependency-management' version '1.1.7'
	id "org.sonarqube" version "7.2.3.7755"
}

group = 'com.sysco'
version = '0.0.1-SNAPSHOT'
description = 'Your project description here'

java {
	toolchain {
		languageVersion = JavaLanguageVersion.of(21)
	}
}

configurations {
	compileOnly {
		extendsFrom annotationProcessor
	}
}

repositories {
	mavenCentral()
}

dependencies {
	// Spring Boot Starters
	implementation 'org.springframework.boot:spring-boot-starter-webmvc'
	implementation 'org.springframework.boot:spring-boot-starter-actuator'
	
	// API Documentation
	implementation 'org.springdoc:springdoc-openapi-starter-webmvc-ui:3.0.1'
	
	// Lombok (optional - reduces boilerplate)
	compileOnly 'org.projectlombok:lombok'
	annotationProcessor 'org.projectlombok:lombok'
	
	// Testing
	testImplementation 'org.springframework.boot:spring-boot-starter-test'
	testRuntimeOnly 'org.junit.platform:junit-platform-launcher'
}

ext.getSonarProperties = {
	def props = new Properties()
	file("sonar-project.properties").withInputStream { props.load(it) }
	return props
}

sonar {
	def props = getSonarProperties()
	properties {
		props.each { prop -> property "${prop.key}", "${prop.value}" }
	}
}

tasks.named('test') {
	useJUnitPlatform()
	finalizedBy tasks.named('jacocoTestReport')
}

tasks.named('jacocoTestReport') {
	dependsOn tasks.named('test')
	reports {
		xml.required = true
		csv.required = false
		html.required = true
	}
}

tasks.named('sonar') {
	dependsOn tasks.named('jacocoTestReport')
}
```

---

## 📄 File 2: settings.gradle

```groovy
rootProject.name = 'your-project-name'
```

**Replace**: `'your-project-name'` with your actual project name

---

## 📄 File 3: sonar-project.properties

```properties
sonar.projectKey=your-project-key
sonar.projectName=Your Project Name
sonar.projectVersion=0.0.1-SNAPSHOT
sonar.sources=src/main
sonar.tests=src/test
sonar.language=java
sonar.java.binaries=build/classes/java/main
sonar.sourceEncoding=UTF-8
```

**Replace**:
- `your-project-key`: Unique identifier (e.g., `com.sysco.ifg.newproject`)
- `Your Project Name`: Display name

---

## 📄 File 4: .gitignore

```
# Build directories
/build/
/bin/
/target/
.gradle
.m2

# IDE
.idea/
*.iml
*.iws
*.ipr
.vscode/
*.swp
*.swo

# OS
.DS_Store
Thumbs.db

# Test coverage
coverage/
jacoco

# Environment
.env
.env.local

# Logs
*.log
logs/
```

---

## 📄 File 5: .gitattributes

```
* text=auto
*.java text eol=lf
*.gradle text eol=lf
*.properties text eol=lf
*.md text eol=lf
*.json text eol=lf
*.xml text eol=lf
*.yaml text eol=lf
*.yml text eol=lf
```

---

## 📄 File 6: README.md

```markdown
# {Your Project Name}

Sysco International Food Group - {Project Description}

## Tech Stack

- **Java**: 21
- **Framework**: Spring Boot 4.0.3
- **Build**: Gradle 8.7+
- **Testing**: JUnit 5
- **Coverage**: JaCoCo
- **Quality**: SonarQube

## Quick Start

### Prerequisites

- Java 21 or higher
- Gradle 8.7+ (included via wrapper)
- Git

### Build

```bash
./gradlew clean build
```

### Run

```bash
./gradlew bootRun
```

### Test

```bash
./gradlew test
```

### Generate Coverage Report

```bash
./gradlew jacocoTestReport
# View report at: build/reports/jacoco/test/html/index.html
```

### Run SonarQube Analysis

```bash
./gradlew sonar
```

## Project Structure

```
src/
├── main/
│   ├── java/
│   │   └── com/sysco/{project}/api/
│   │       ├── Application.java
│   │       ├── controllers/
│   │       ├── services/
│   │       ├── models/
│   │       ├── dto/
│   │       ├── config/
│   │       ├── exceptions/
│   │       ├── middleware/
│   │       └── utils/
│   └── resources/
│       └── application.properties
└── test/
    ├── java/
    └── resources/
```

## API Documentation

When running locally, access Swagger UI at:
```
http://localhost:8080/api/swagger-ui.html
```

## Database Migrations

Migrations are managed using Flyway (if configured). Run:

```bash
./gradlew flywayMigrate
```

## Gradle Commands

| Command | Purpose |
|---------|---------|
| `./gradlew build` | Build the project |
| `./gradlew test` | Run all tests |
| `./gradlew bootRun` | Run application |
| `./gradlew clean` | Clean build artifacts |
| `./gradlew jacocoTestReport` | Generate coverage |
| `./gradlew sonar` | SonarQube analysis |

## IDE Setup

### IntelliJ IDEA

1. Open project
2. Right-click project → Gradle → Refresh Gradle Project
3. Configure SDK: Project Settings → Project Structure → SDK → Java 21

### VS Code

1. Install extensions: Extension Pack for Java
2. Open project
3. VS Code auto-configures Gradle

## Contributing

1. Create a feature branch: `git checkout -b feature/IFG-XXX`
2. Make changes and commit: `git commit -m "IFG-XXX: Description"`
3. Push and create Pull Request

## License

© Sysco Corporation - All rights reserved

---

**Based on**: ifg-swift-api architecture  
**Last Updated**: 2026-07-06
```

---

## 📄 File 7: Application.java

**Location**: `src/main/java/com/sysco/{your-project}/api/Application.java`

```java
package com.sysco.{your-project}.api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Spring Boot application entry point.
 * Starts the {Your Project Name} API service.
 */
@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}

}
```

**Replace**: `{your-project}` with your project package name

---

## 📄 File 8: application.properties

**Location**: `src/main/resources/application.properties`

```properties
# Application Configuration
spring.application.name={your-project-name}
spring.profiles.active=dev

# Server Configuration
server.port=8080
server.servlet.context-path=/api
server.error.include-message=always
server.error.include-stacktrace=on_param

# Logging Configuration
logging.level.root=INFO
logging.level.com.sysco=DEBUG
logging.level.org.springframework.web=WARN
logging.level.org.springframework.security=DEBUG
logging.pattern.console=%d{HH:mm:ss.SSS} [%thread] %-5level %logger{36} - %msg%n

# OpenAPI/Swagger Configuration
springdoc.api-docs.path=/v3/api-docs
springdoc.swagger-ui.path=/swagger-ui.html
springdoc.swagger-ui.operations-sorter=method
springdoc.swagger-ui.tags-sorter=alpha

# Actuator Configuration
management.endpoints.web.exposure.include=health,info,metrics
management.endpoint.health.show-details=always
```

**Update**: Replace `{your-project-name}` with your actual project name

---

## 📄 File 9: ApplicationTests.java

**Location**: `src/test/java/com/sysco/{your-project}/api/ApplicationTests.java`

```java
package com.sysco.{your-project}.api;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * Basic integration test for the Spring Boot application.
 * Verifies that the application context loads successfully.
 */
@SpringBootTest
class ApplicationTests {

	@Test
	void contextLoads() {
		// Application context loads without errors
	}

}
```

**Replace**: `{your-project}` with your project package name

---

## 📄 File 10: .idea/.gitignore

**Location**: `.idea/.gitignore`

```
# IDE files to ignore
*.xml
*.iml
*.iws
*.ipr
.gradle
workspace.xml
vcs.xml
misc.xml
gradle.xml
compiler.xml
.name
```

---

## 📄 File 11: gradle-wrapper.properties

**Location**: `gradle/wrapper/gradle-wrapper.properties`

```properties
distributionBase=GRADLE_USER_HOME
distributionPath=wrapper/dists
distributionUrl=https\://services.gradle.org/distributions/gradle-8.7-bin.zip
networkTimeout=10000
zipStoreBase=GRADLE_USER_HOME
zipStorePath=wrapper/dists
```

**Note**: Generated automatically by `gradle wrapper` command

---

## 📄 File 12: .paastry/config.yaml (Optional)

**Location**: `.paastry/config.yaml`

```yaml
project_name: {your-project-name}
version: 0.0.1-SNAPSHOT
description: {Your project description}

java:
  version: 21
  
spring_boot:
  version: 4.0.3
  
gradle:
  version: 8.7

testing:
  framework: junit5
  coverage: jacoco
  
quality:
  code_analysis: sonarqube
  
documentation:
  api: springdoc-openapi
```

---

## 🎯 HOW TO USE THIS BOILERPLATE

1. **Copy all files** to your new project directory
2. **Replace placeholders**:
   - `{your-project}` → Your project package name (e.g., `xyz`, `myservice`)
   - `{your-project-name}` → Your project name (e.g., `my-service`, `xyz-api`)
   - `Your project description` → Brief description
3. **Run first build**:
   ```bash
   ./gradlew clean build
   ```
4. **Verify**:
   ```bash
   ./gradlew test
   ```

---

**Ready to use!** Copy these files and customize for your project.
