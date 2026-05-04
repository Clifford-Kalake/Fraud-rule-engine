# Fraud Rule Engine Service

A production-grade fraud detection system built as part of the Software Engineer assessment.

## Features

- Pluggable Rule Engine using Strategy Pattern
- Pure, testable fraud rules with service-level enrichment
- Comprehensive transaction evaluation and alert generation
- RESTful API with OpenAPI documentation
- MySQL persistence
- Docker support

## Tech Stack

- **Java 17**
- **Spring Boot 4.0.6**
- **Spring Data JPA + Hibernate**
- **MapStruct** (for clean mapping)
- **Lombok**
- **MySQL 8**
- **Bean Validation**
- **SpringDoc OpenAPI**

## Quick Start

### Using Docker (Recommended)

```bash
docker-compose up --build