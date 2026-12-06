# QuizApp Backend (Monolithic Architecture)

A Java-based monolithic backend service for managing a question bank, generating randomized quizzes by category, and evaluating user submissions.

## Overview

This application provides a RESTful API built with a monolithic architecture. All core domains—question management, quiz generation, and score calculation—reside within a single deployable unit and share a unified database layer.

## Features

- **Question Management:** Create, retrieve, update, and delete multiple-choice questions categorized by topic and difficulty level.
- **Dynamic Quiz Generation:** Generate custom quizzes by filtering questions based on category and desired question count.
- **Automated Grading:** Submit user responses and calculate final quiz scores automatically.
- **Monolithic Architecture:** Unified codebase for streamlined local development, testing, and single-artifact deployment.

## Tech Stack

- **Language:** Java
- **Framework:** Spring Boot (Spring Web, Spring Data JPA)
- **Database:** PostgreSQL / MySQL *(update to match your `application.properties`)*
- **Build Tool:** Maven

## Project Structure

```text
QuizApp-backend-Monolithic-/
└── quizapp/
    ├── src/
    │   ├── main/
    │   │   ├── java/com/harsh/quizapp/   # Controllers, Services, Repositories, Models
    │   │   └── resources/
    │   │       └── application.properties
    │   └── test/
    └── pom.xml
