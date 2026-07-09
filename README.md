# Document Service

A Spring Boot microservice that accepts document uploads (PDF), extracts text, creates searchable text chunks and stores both document metadata and chunks. The service exposes a small REST API for uploading documents, retrieving document metadata and chunks, and deleting documents.

This repository contains the application source, configuration, and tests.

## Key features
- Upload PDF documents and process them (text extraction + chunking)
- Store document metadata (JPA entity `Document`)
- Store text chunks (`DocumentChunk`) for per-page / per-chunk access
- Publish events to Kafka after processing (producer exists in code)
- Supports MinIO (S3-compatible) for document storage

## Requirements
- Java 21
- Maven (wrapper included: `./mvnw`)
- Docker & Docker Compose (optional, for running Postgres / MinIO / Kafka locally)

## Build
From the project root run:

```bash
./mvnw clean package
```

This will compile the project and produce a JAR under `target/`.

## Run (local development)
By default the application expects a PostgreSQL database and other services configured in `src/main/resources/application.properties`.

You can run the app with:

```bash
# Run with the Maven wrapper
./mvnw spring-boot:run

# Or run packaged jar
java -jar target/document-service-0.0.1-SNAPSHOT.jar
```

## Docker Compose (optional)
A `docker-compose.yaml` is present to help run dependencies like Postgres, MinIO and Kafka locally. To start dependencies:

```bash
docker compose up -d
```

Make sure the connection settings in `src/main/resources/application.properties` match the Docker compose services or override them with environment variables.

## Configuration
Default configuration is in `src/main/resources/application.properties`. Important values:

- `spring.datasource.*` — JDBC URL, username, password (Postgres)
- `spring.kafka.bootstrap-servers` — Kafka bootstrap address
- `minio.endpoint`, `minio.accessKey`, `minio.secretKey`, `minio.bucketName` — MinIO settings

You can override properties with environment variables or use a different `application-*.properties` file for each profile.

## REST Endpoints
Controller: `com.glowrise.documentservice.controller.DocumentController`

Base path: `/api/document`

- POST `/api/document/upload`
  - Form file upload (`file` multipart field)
  - Returns: document id (String)
  - Example:

    ```bash
    curl -v -F "file=@/path/to/file.pdf" http://localhost:8080/api/document/upload
    ```

- GET `/api/document/{id}`
  - Returns JSON with document metadata (DocumentDTO)
  - Example:

    ```bash
    curl -v http://localhost:8080/api/document/123e4567-e89b-12d3-a456-426614174000
    ```

- GET `/api/document/{id}/chunks`
  - Returns JSON array of `DocumentChunkDTO` objects for the document
  - Example:

    ```bash
    curl -v http://localhost:8080/api/document/123e4567-e89b-12d3-a456-426614174000/chunks
    ```

- DELETE `/api/document/{id}`
  - Deletes the document and its related chunks
  - Example:

    ```bash
    curl -X DELETE http://localhost:8080/api/document/123e4567-e89b-12d3-a456-426614174000
    ```

## Tests
Run unit and integration tests with:

```bash
./mvnw test
```

If you want to run only the integration test that targets the controller added in `src/test/java/.../controller/DocumentControllerIT.java`:

```bash
./mvnw -Dtest=DocumentControllerIT test
```

Notes:
- Tests are written using Spring Boot test support and Mockito for mocking service/mapper layers.
- The repository includes a simple `DocumentServiceApplicationTests` that validates the Spring context loads.

## Project structure (high level)
- `src/main/java/com/glowrise/documentservice/controller` — REST controllers
- `src/main/java/com/glowrise/documentservice/service` — business logic
- `src/main/java/com/glowrise/documentservice/repository` — Spring Data JPA repositories
- `src/main/java/com/glowrise/documentservice/model` — JPA entities (`Document`, `DocumentChunk`, `DocumentStatus`)
- `src/main/java/com/glowrise/documentservice/dto` — DTO objects
- `src/main/java/com/glowrise/documentservice/producer` — Kafka producer

## Useful links in code
- Controller: `src/main/java/com/glowrise/documentservice/controller/DocumentController.java`
- Main application: `src/main/java/com/glowrise/documentservice/DocumentServiceApplication.java`

## Contributing
- Open an issue to discuss changes
- Create a feature branch, add tests, and open a pull request

## Troubleshooting
- If you see database connection errors, confirm Postgres is running and `spring.datasource.*` values are correct.
- For MinIO / Kafka connectivity, verify endpoints/credentials and that services are reachable from the app.

---
Generated README for developer onboarding and quick reference. If you would like a shorter README for the repo homepage or additional docs (e.g. architecture diagram, sequence flows), tell me which items to include and I will add them.
