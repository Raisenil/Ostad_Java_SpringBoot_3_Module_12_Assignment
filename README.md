# Ostad_Java_SpringBoot_3_Module_12_Assignment

Library Management — a small Spring Boot REST API for managing a collection of books. This repository contains a simple CRUD API plus a few query endpoints implemented using the Java Stream API.

## What this project contains

- A Spring Boot application exposing REST endpoints to add, retrieve, update, and delete books.
- Query endpoints to find books by author, genre, and publication, and a publication summary endpoint that aggregates counts.
- A Postman collection and environment (in `postman/`) to exercise the API and seed sample data.

## Prerequisites

- Java 17+ (or a JDK compatible with Spring Boot 3)
- Maven (the repo includes the Maven wrapper `mvnw.cmd` for Windows)
- Postman (optional, to use the provided collection)

## Build and run (Windows)

From the repository root, you can run the app using the Maven wrapper:

```bash
mvnw.cmd spring-boot:run
```

Or build and run the jar produced by Maven:

```bash
mvnw.cmd package
java -jar target/*.jar
```

Run the test suite:

```bash
mvnw.cmd test
```

The app runs by default on http://localhost:8080 and the controllers are mapped under `/api` (so base URL: `http://localhost:8080/api`).

## API Endpoints

All endpoints are under `/api/books`.

1. POST /api/books
   - Add a new book.
   - Body (JSON):
     {
       "title": "...",
       "author": "...",
       "publication": "...",
       "publicationYear": 2020,
       "availableCopies": 5,
       "genre": "FICTION|NON_FICTION|SCIENCE_FICTION|FANTASY"
     }

2. GET /api/books
   - Get all books.

3. GET /api/books/{id}
   - Get a specific book by ID.

4. PUT /api/books/{id}
   - Update a book. Same JSON body as POST.

5. DELETE /api/books/{id}
   - Delete a book by ID.

6. GET /api/books/author/{authorName}
   - Find all books by a specific author (case-insensitive).

7. GET /api/books/genre/{genre}
   - Find all books in a specific genre. Use enum values: FICTION, SCIENCE_FICTION, NON_FICTION, FANTASY.

8. GET /api/books/publication/{publication}
   - Get all books by publication (case-insensitive).
   - If the publication contains spaces, URL-encode them (e.g., `Prentice%20Hall`).

9. GET /api/books/publication/{publication}/summary
   - Returns a JSON with: publication name, total number of books for that publication, and total available copies across those books.

Example curl (Windows PowerShell / cmd) — get books for the publication "Prentice Hall":

```bash
curl "http://localhost:8080/api/books/publication/Prentice%20Hall"
```

## Postman collection (import and seed)

A Postman collection and environment have been added to `postman/`:

- `postman/LibraryManagement.postman_collection.json` — contains requests for all endpoints and a folder `Seed - Add Books` with 10 sample POST requests to populate the database.
- `postman/LibraryManagement.postman_environment.json` — environment variables (base_url, bookId, authorName, genre, publication).

To use the collection:

1. Open Postman → Import → select the collection JSON file.
2. Import the environment JSON and select it.
3. Open the collection and run the folder `Seed - Add Books` using the Postman Runner to add the 10 sample books in sequence.

After seeding, run `GET /api/books` to verify that the data is present.

## Seeding with curl

If you prefer to seed the data with curl, execute each POST (example below for one book). Repeat for each sample in the collection.

```bash
curl -X POST "http://localhost:8080/api/books" -H "Content-Type: application/json" -d "{\"title\":\"Effective Java\",\"author\":\"Joshua Bloch\",\"publication\":\"Prentice Hall\",\"publicationYear\":2018,\"availableCopies\":5,\"genre\":\"NON_FICTION\"}"
```