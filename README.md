# Numberseven Spring Boot Application

This is a simple Spring Boot application written in Java using Gradle as the build tool. The project is located in the `numberseven` directory.

## Prerequisites

- Java Development Kit (JDK) 17 or later installed and `JAVA_HOME` configured.
- Gradle wrapper is included; no need to install Gradle separately.
- Git (optional) for cloning the repository.

## Project Structure

```
├── build.gradle
├── settings.gradle
├── src
│   ├── main
│   │   ├── java/com/testitgroup/numberseven
│   │   │   ├── NumbersevenApplication.java
│   │   │   ├── UniversityDTO.java
│   │   │   └── UniversityService.java
│   │   └── resources
│   │       ├── application.properties
│   │       ├── static/
│   │       └── templates/
│   └── test
│       └── java/com/testitgroup/numberseven/NumbersevenApplicationTests.java
├── universities_indonesia.csv
└── README.md (this file)
```

The application appears to process a CSV of Indonesian universities; adjust accordingly if you modify it.

## Building the Application

Use the provided Gradle wrapper to compile and package the application.

```bash
# run from project root (numberseven directory)
./gradlew clean build
```

This will compile the code, run tests, and produce a JAR in `build/libs`.

## Running the Application

You can run the Spring Boot application in several ways:

### 1. Using Gradle

```bash
./gradlew bootRun
```

The application will start on the default port `8080` unless changed in `application.properties`.
The CSV file will be automatically generated when application is running.

![running log](screenshoot.jpg)

## CSV File

The file `universities_indonesia.csv` is the output of this application, delete and try running the application to see result. `universities_indonesia_1.csv` is used for reference.

## Configuration

The `src/main/resources/application.properties` file holds configuration properties. Modify it to change server port or other settings. For example:

```properties
server.port=8080
```

## Testing

To run unit tests:

```bash
./gradlew test
```

Test reports are generated under `build/reports/tests/test`.


## Troubleshooting

- **Java version mismatch**: ensure `java -version` matches expected JDK 17+.
- **Port already in use**: change `server.port` or stop the conflicting service.
- **Dependencies fail to resolve**: run `./gradlew --refresh-dependencies`.

## License

This project has no license specified; add one if you intend to share it.

---

Feel free to update this README with project-specific details or instructions.