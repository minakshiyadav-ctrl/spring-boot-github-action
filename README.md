# Build and Test Spring Boot Application using GitHub Actions

A small Spring Boot REST API demonstrating an automated Maven build and test
pipeline with GitHub Actions.

## Requirements

- Java 17
- Maven 3.6.3 or later
- Git

## Run locally

```bash
mvn clean test
mvn spring-boot:run
```

Open this URL in a browser:

```text
http://localhost:8080/api/greeting?name=Minakshi
```

Expected response:

```text
Hello, Minakshi! Welcome to Spring Boot.
```

If the `name` parameter is omitted, the API uses `Developer` by default.

## Run the full build

```bash
mvn clean verify
```

## GitHub Actions workflow

The workflow is located at:

```text
.github/workflows/build-and-test.yml
```

It runs on every push and pull request targeting `main` or `release`.

The workflow:
1. Checks out the repository.
2. Sets up Java 17.
3. Caches Maven dependencies.
4. Runs `mvn clean verify`, which compiles the application and runs the tests.

## Push the project to GitHub

Create an empty GitHub repository, then run these commands from this project folder:

```bash
git init
git add .
git commit -m "Add Spring Boot application with GitHub Actions"
git branch -M main
git remote add origin https://github.com/YOUR-USERNAME/YOUR-REPOSITORY.git
git push -u origin main
```

Replace the remote URL with your own GitHub repository URL.

## Project structure

```text
springboot-github-actions/
├── .github/
│   └── workflows/
│       └── build-and-test.yml
├── src/
│   ├── main/java/com/example/demo/
│   │   ├── SpringbootGithubActionsApplication.java
│   │   ├── controller/GreetingController.java
│   │   └── service/GreetingService.java
│   └── test/java/com/example/demo/
│       ├── controller/GreetingControllerIntegrationTest.java
│       └── service/GreetingServiceTest.java
├── .gitignore
├── pom.xml
└── README.md
```
