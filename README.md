# ai_training

A sandbox project for exploring **Claude Code** and learning how to use AI in day-to-day software development.

## Purpose (For training )

This repo is a personal training ground to get hands-on with Claude Code — an AI coding agent that runs in the terminal, IDE, and desktop app. The goal is to build intuition for using AI in the everyday development loop: exploring code, writing features, debugging, refactoring, and managing git.

## What is Claude Code?

Unlike a chat window, Claude Code can **act** on your machine (with your permission): read and edit files, run commands, search the codebase, run tests, and use git.

### The core loop for daily dev work

1. **Ask in plain language** — e.g. "fix the failing test in auth.py", "add a dark mode toggle", "why is this function slow?"
2. **Explore & plan** — Claude reads the relevant code first, then proposes changes.
3. **Edit & verify** — applies changes, runs tests/build, reports results honestly.
4. **Review** — every file change and command is visible to you.

## Things to try

| Task | Example prompt |
|------|----------------|
| Understand a codebase | "Explain the architecture of this project" |
| Write code | "Add a function that validates email addresses, with tests" |
| Debug | "This throws a NullReferenceException — find and fix it" |
| Git workflow | "Create a branch, commit these changes, open a PR" |
| Refactor | "Simplify this file without changing behavior" |
| Learn | "What does this regex do?" / "Compare REST vs GraphQL for my case" |

## Handy built-in features

- **Slash commands** like `/init` (document a codebase), `/review` (review a PR), `/security-review`.
- **Skills** — specialized helpers (create Word/Excel/PDF files, deep research, scheduled tasks).
- **Plan mode** — Claude designs an approach and you approve before any code changes.
- **Memory** — Claude can remember your preferences across sessions.

---

## Sample project: Visitor Counter (Spring Boot)

A small Spring Boot web application that displays how many times the site has
been visited. The page is styled with **Bootstrap 5**; the count is served by
Spring MVC + Thymeleaf, with a JSON API for refreshing the number without a
full page reload.

### Features

- Increments the visitor count on every page load (`GET /`)
- Bootstrap-styled landing page (`src/main/resources/templates/index.html`)
- JSON endpoint `GET /api/count` returning `{"count": <number>}`
- Count is **persisted to `visitor-count.txt`**, so it survives restarts
- Thread-safe counter (`AtomicLong`)

### Tech stack

| Component   | Version  |
|-------------|----------|
| Java        | 17       |
| Spring Boot | 3.2.5    |
| Build tool  | Maven    |
| UI          | Thymeleaf + Bootstrap 5 (CDN) |

### Project layout

```
.
├── pom.xml                         # Maven build + dependencies
├── mvnw / mvnw.cmd                 # Maven wrapper (no local Maven needed)
├── .mvn/wrapper/                   # Wrapper config
└── src
    ├── main
    │   ├── java/com/example/visitorcounter
    │   │   ├── VisitorCounterApplication.java        # main()
    │   │   ├── controller/VisitorController.java      # serves the HTML page
    │   │   ├── controller/VisitorRestController.java  # /api/count JSON
    │   │   └── service/VisitorCounterService.java     # counter + persistence
    │   └── resources
    │       ├── application.properties
    │       └── templates/index.html
    └── test/java/com/example/visitorcounter
        └── VisitorCounterApplicationTests.java
```

### Prerequisites

This machine does **not** currently have Java or Maven installed. Install a JDK
first (the Maven wrapper will download Maven itself):

- **JDK 17+** — e.g. [Eclipse Temurin 17](https://adoptium.net/temurin/releases/?version=17)
- Make sure `JAVA_HOME` is set and `java -version` works.

### Build & run

Using the bundled Maven wrapper (recommended):

```bash
# Windows (PowerShell / cmd)
.\mvnw.cmd spring-boot:run

# macOS / Linux / Git Bash
./mvnw spring-boot:run
```

Or, if you already have Maven installed:

```bash
mvn spring-boot:run
```

Then open <http://localhost:8080>. Each refresh bumps the visitor count.

### Build a runnable JAR

```bash
.\mvnw.cmd clean package
java -jar target/visitor-counter-0.0.1-SNAPSHOT.jar
```

### Run the tests

```bash
.\mvnw.cmd test
```

### Configuration

Settings live in `src/main/resources/application.properties`:

| Property                | Default              | Description                          |
|-------------------------|----------------------|--------------------------------------|
| `server.port`           | `8080`               | HTTP port                            |
| `visitor.counter.file`  | `visitor-count.txt`  | File the count is persisted to       |
