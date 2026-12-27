# U — Microblogging Web Application

U is a microblogging web application inspired by Twitter, developed as a collaborative final project for the Software Engineering for Web Applications course at Universitat Pompeu Fabra (UPF).

The project integrates a browser-based interface, a Java backend and a relational database, providing a platform where users can publish posts, interact with other users and manage their profiles.

## Features

- User registration, login and logout
- Global and personalized timelines
- Creation and deletion of posts
- Comments and likes
- Following and unfollowing users
- User profiles and profile editing
- Administration of users and published content
- Client-side validation and asynchronous interface updates

## Technologies

| Layer | Technologies |
| --- | --- |
| Frontend | HTML, CSS, JavaScript, jQuery, JSP |
| Backend | Java 21, Jakarta Servlets (Jakarta EE 10) |
| Database | SQLite, SQL, JDBC |
| Build and runtime | Apache Maven, Eclipse Jetty |

## Architecture

The project follows a Model–View–Controller (MVC) approach, with additional service and repository layers separating HTTP request handling, application logic and database access.

- **Controllers:** process HTTP requests and coordinate application operations.
- **Models:** represent users and posts.
- **Services:** implement application and business logic.
- **Repositories:** perform database operations through JDBC.
- **Views:** JSP pages, HTML templates, CSS, JavaScript and image assets.

The initial SQLite schema defines users, posts, follow relationships and likes. The application creates its local database using the original `DB.txt` initialization script.

## Repository structure

```text
u-social-network-java/
├── src/
│   └── main/
│       ├── java/epaw/lab4/
│       │   ├── controller/
│       │   ├── model/
│       │   ├── repository/
│       │   ├── service/
│       │   └── util/
│       └── webapp/
├── docs/
│   └── project-report.pdf
├── DB.txt
├── pom.xml
├── .gitignore
└── README.md
```

## Getting started

### Requirements

- Java Development Kit (JDK) 21
- Apache Maven (the original project recommends Maven 3.9)

From the repository root, run:

```bash
mvn jetty:run
```

Open [http://localhost:8080](http://localhost:8080) in a browser. On first initialization, the application uses `DB.txt` to create the local SQLite database. Register a local test account to explore the application.

To build the WAR package:

```bash
mvn clean package
```

The packaged application is generated at `target/lab1.war`.

These instructions reflect the original project documentation; the application has not been independently built or run for this portfolio.

## Project documentation

The [original final report](docs/project-report.pdf) (in Catalan) documents the system requirements, architectural design, UML diagrams, database design and implementation.

## Academic context

This repository presents the original group coursework as a software engineering portfolio project. The original source code, assets, database initialization script and final report are preserved. Generated build artifacts, machine-specific metadata and the populated database dump are omitted.

The implementation is intended for educational use in a local environment. The original database initializer contains a demo administrator account, and the original authentication implementation stores passwords without secure hashing. Do not enter real credentials or deploy the application publicly as-is.
