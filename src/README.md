# KOPPLA SPRING BOOT TEST

This is the Spring Boot REST API test.
It's been a while since I've worked with Spring Boot or Java, but I had fun researching and remembering this. 

## Requirements

- Java 21
- Maven
- MySQL DB: `koppla_test` and table name: `koppla_test`

## How to run

1. Download the project
2. Create MySQL db and run it;
3. API available at `http://localhost:8080/api/items`

## Endpoints
- GET: /api/items
- Get by id: /api/items/{id}
- POST: /api/items
  - Body eg: {"name": "Item1", "description": "Item description"}