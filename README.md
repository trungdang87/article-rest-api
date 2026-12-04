# Article REST API

A small Java 17 / Spring Boot REST API using Spring Data JPA and a file-based H2 database.

## Requirements

- Java 17+
- Maven 3.6+ (or use the Maven wrapper if you add one)

Check your environment:

```bash
java -version
mvn -version
```

## Run

From the project directory:

```bash
mvn spring-boot:run
```

The API starts at `http://localhost:8080`.

The H2 database is stored in `./data/articles-db` and persists between restarts.

## Endpoints

| Method | URL | Purpose |
|---|---|---|
| POST | `/api/articles` | Create an article |
| GET | `/api/articles` | List all articles |
| GET | `/api/articles/{id}` | Get one article |
| PUT | `/api/articles/{id}` | Update an article |
| DELETE | `/api/articles/{id}` | Delete an article |

## Try it with curl

Create:

```bash
curl -i -X POST http://localhost:8080/api/articles \
  -H "Content-Type: application/json" \
  -d '{"title":"Learning Spring Boot","content":"Build a simple REST API with Java."}'
```

List:

```bash
curl -i http://localhost:8080/api/articles
```

Get by ID:

```bash
curl -i http://localhost:8080/api/articles/1
```

Update:

```bash
curl -i -X PUT http://localhost:8080/api/articles/1 \
  -H "Content-Type: application/json" \
  -d '{"title":"Spring Boot CRUD","content":"Updated article content."}'
```

Delete:

```bash
curl -i -X DELETE http://localhost:8080/api/articles/1
```

## H2 database console

Open `http://localhost:8080/h2-console` in your browser.

Use:

- JDBC URL: `jdbc:h2:file:./data/articles-db`
- User Name: `sa`
- Password: leave blank

Then run:

```sql
SELECT * FROM ARTICLES;
```

## Project structure

```text
src/main/java/com/example/articlerestapi/
├── ArticleRestApiApplication.java
└── article/
    ├── Article.java
    ├── ArticleRequest.java
    ├── ArticleRepository.java
    ├── ArticleService.java
    └── ArticleController.java

src/main/resources/
└── application.properties
```

## Request flow

```text
HTTP request
    |
    v
ArticleController  (REST endpoints, request/response)
    |
    v
ArticleService     (business logic)
    |
    v
ArticleRepository (Spring Data JPA)
    |
    v
H2 database        (SQL storage)
```

## What to review

1. `@RestController`, `@RequestMapping`, `@GetMapping`, `@PostMapping`
2. `@RequestBody`, `@PathVariable`, `@Valid`
3. Constructor dependency injection
4. `@Service` and separation of controller/business logic
5. `JpaRepository` and CRUD methods
6. JPA entity mapping: `@Entity`, `@Id`, `@GeneratedValue`
7. HTTP status codes: 201 Created, 200 OK, 204 No Content, 404 Not Found
8. Validation with `@NotBlank` and `@Size`

This is intentionally a small learning project. For a production API, consider DTO response types, centralized exception handling, pagination, database migrations, authentication, and integration tests.
