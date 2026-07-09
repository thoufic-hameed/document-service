DEVELOPMENT NOTES

This document contains extra development and testing information for contributors.

1) Running the app locally

- The application expects the database and other dependencies to be available. The simplest local setup is using Docker Compose (there is a `docker-compose.yaml` in the project root).

  Start dependencies:

  ```bash
  docker compose up -d
  ```

  Then run the application via Maven:

  ```bash
  ./mvnw spring-boot:run
  ```

2) Running tests

- Run all tests:

  ```bash
  ./mvnw test
  ```

- Run a single test class (unit or integration):

  ```bash
  ./mvnw -Dtest=DocumentControllerIT test
  ```

3) Integration test notes

- `src/test/java/com/glowrise/documentservice/controller/DocumentControllerIT.java` is an integration-style test that uses `@SpringBootTest` and `@AutoConfigureMockMvc` while mocking the `DocumentService` and `DocumentMapper` beans with `@MockBean`.
- The test focuses on controller behavior, HTTP mapping, validation and responses (success, not-found and error scenarios).

4) Important config keys (in `src/main/resources/application.properties`)

- `spring.datasource.*` — JDBC connection settings for Postgres
- `minio.*` — MinIO settings
- `spring.kafka.bootstrap-servers` — Kafka broker list

5) Where to add features

- Controllers: `src/main/java/com/glowrise/documentservice/controller`
- Services: `src/main/java/com/glowrise/documentservice/service`
- Repositories: `src/main/java/com/glowrise/documentservice/repository`
- DTOs: `src/main/java/com/glowrise/documentservice/dto`
- Models: `src/main/java/com/glowrise/documentservice/model`

6) Running with different profiles

- You can create `application-local.properties` or `application-dev.properties` and run with `--spring.profiles.active=local` to override defaults.

7) Common troubleshooting

- Missing test dependencies / compilation errors: ensure `spring-boot-starter-test` is present in `pom.xml` and that the Maven wrapper downloads dependencies (`./mvnw -U clean package`).
- If tests fail with connectivity issues, use mocks or set up dockerized dependencies mentioned above.

If you'd like, I can add a `Makefile` or `scripts/` helpers to simplify common tasks (build, run, test, docker-up).
