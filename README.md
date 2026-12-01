# Personal Finance App — Java Full Stack Project

![Java](https://img.shields.io/badge/Java-Core-E76F00?logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-Planned-6DB33F?logo=springboot&logoColor=white)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-Planned-4169E1?logo=postgresql&logoColor=white)
![Angular](https://img.shields.io/badge/Angular-Planned-DD0031?logo=angular&logoColor=white)
![Status](https://img.shields.io/badge/Status-In%20Progress-orange)

[Overview](#overview) · [Technologies](#technologies) · [Objectives](#project-objectives) · [Features](#feature-roadmap) · [Architecture](#planned-architecture) · [Getting Started](#getting-started)

## Overview

Personal Finance App is an incremental software development project designed to manage personal income, expenses, and savings.

The application is intended to evolve from a Java console program into a full stack solution with a REST API, relational database, and Angular user interface. Development emphasizes readable code, appropriate software design, validation, testing, and maintainability.

The project applies concepts studied in a separate Java Full Stack Learning Roadmap repository. This repository focuses on the application itself rather than standalone learning exercises.

## Technologies

| Layer | Technology | Role |
|---|---|---|
| Core | Java | Business logic and domain models |
| Backend | Spring Boot, Maven | Planned REST API and build tooling |
| Persistence | PostgreSQL, JPA/Hibernate | Planned relational storage |
| Frontend | Angular, TypeScript | Planned user interface |
| Testing | JUnit, Mockito | Planned automated testing |
| DevOps | Git, GitHub Actions, Docker | Planned version control workflow, automation and deployment |

## Project Objectives

- Manage income and expense records and organize transactions by category.
- Calculate balance and savings percentage using validated inputs.
- Separate business logic from input/output responsibilities.
- Develop a REST API with consistent validation and error responses.
- Persist financial records in a relational database.
- Build a user interface connected to the backend.
- Apply automated testing and incremental code quality improvements.
- Provide reproducible setup instructions and a demonstrable application.

## Feature Roadmap

The following checklist describes the planned application scope. Features are marked complete only after implementation and verification.

<details open>
<summary><strong>Version 1 — Java Console Application</strong></summary>

- [ ] Register sample income and expenses.
- [ ] Calculate balance and savings percentage.
- [ ] Validate basic inputs and handle relevant edge cases.
- [ ] Organize calculations into readable methods.

</details>

<details>
<summary><strong>Version 2 — Object-Oriented Design</strong></summary>

- [ ] Model transactions and categories.
- [ ] Separate business logic from console input/output.
- [ ] Refactor using Clean Code and appropriate SOLID principles.
- [ ] Add tests for calculations and edge cases.

</details>

<details>
<summary><strong>Version 3 — Spring Boot REST API</strong></summary>

- [ ] Implement CRUD operations for transactions and categories.
- [ ] Configure PostgreSQL persistence.
- [ ] Introduce DTOs, validation, and consistent error responses.
- [ ] Add unit and integration tests.
- [ ] Implement basic security according to project scope.
- [ ] Document available API endpoints.

</details>

<details>
<summary><strong>Version 4 — Full Stack Application</strong></summary>

- [ ] Build an Angular interface to view, create, and edit transactions.
- [ ] Integrate the frontend with the REST API.
- [ ] Handle loading and error states.
- [ ] Configure an automated build and test workflow.
- [ ] Document setup and technical decisions.
- [ ] Provide a deployed demo or reproducible local setup.

</details>

## Planned Architecture

The target architecture is shown below. The console version does not require these layers yet.

```mermaid
flowchart TD
    A[Angular UI] -->|HTTP / JSON| B[Spring Boot REST Controllers]
    B --> C[Service Layer]
    C --> D[JPA Repositories]
    D --> E[(PostgreSQL)]
```

## Planned Domain Model

| Entity | Responsibility |
|---|---|
| Transaction | Represent an income or expense record |
| Category | Organize financial transactions |

Detailed fields, relationships, and constraints will be documented as the domain model is implemented.

## Example Business Scenario

Using fictional financial records:

| Concept | Amount |
|---|---:|
| Income | $1,000 |
| Expenses | $650 |
| Expected balance | $350 |
| Expected savings rate | 35% |

This is an example of expected business behavior, not an actual application output. Zero-income and invalid-input behavior must be defined and tested.

## Project Structure

Proposed target layout as the application evolves:

```text
personal-finance-app/
├── README.md
├── .gitignore
├── backend/
├── frontend/
├── docs/
└── .github/
    └── workflows/
```

The current repository may contain only the Java console application. New directories should be introduced when needed rather than created prematurely.

## Getting Started

### Prerequisites

- JDK compatible with the current Java project.
- A Java IDE or terminal with the Java compiler available.

Additional dependencies (Maven, PostgreSQL, Node.js, Angular CLI, and Docker) will be documented when introduced.

### Running the application

1. Clone this repository using its GitHub clone URL.
2. Open the Java project in your preferred IDE.
3. Configure the JDK version required by the source code or build configuration.
4. Locate and run the application's `main` method for the console version.

Exact entry point, dependency versions, build commands, database setup, and frontend instructions will be added after the repository structure and implementation are verified.

## Code Quality and Testing

A feature is considered complete when:

- [ ] Expected behavior works.
- [ ] Relevant invalid inputs and edge cases are handled.
- [ ] Names and responsibilities are clear.
- [ ] Automated tests are included where appropriate.
- [ ] Changes are documented with meaningful commits.

Use fictional financial data only. Never commit real personal financial information, credentials, tokens, or secrets.

## Related Learning Repository

This application is developed alongside the **Java Full Stack Developer — 44-Day Learning Roadmap**, which contains independent exercises, technical notes, and learning progress.

[View Java Full Stack Learning Roadmap](https://github.com/gabrielariver/java-fullstack-44-day-roadmap)
-->

## Project Status

Work in progress. The feature checklist and target architecture describe planned development, not verified completed functionality. Screenshots, endpoint documentation, test results, and deployment instructions will be added as the corresponding features are implemented.

## Author

Gabriela Rivera
