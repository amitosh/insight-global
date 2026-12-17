# Insight Global

A Spring Boot REST service that builds an author's history from the HackerRank JSONMock article APIs.

## What the code does

`ArticleUserController` exposes `GET /api/article_users`. Given a username, it:

1. Retrieves the matching author's `about` text from the article-users API.
2. Retrieves the author's articles and adds each non-empty `title` to the history. If `title` is empty, it uses `story_title` instead.
3. Follows the `total_pages` value for both upstream APIs and returns the collected values as a JSON array.

Blank about text and article titles are omitted. The upstream API must be reachable when using the endpoint.

## Requirements

- Java 17 or later
- Internet access to download Maven dependencies and call the JSONMock API

The Maven wrapper is included, so a separate Maven installation is not required.

## Run the application

From the project root, run:

```powershell
.\mvnw.cmd spring-boot:run
```

The service starts on port `8080` by default. Request an author's history with:

```text
http://localhost:8080/api/article_users?username=coloneltcb
```

For example, using `curl`:

```powershell
curl.exe "http://localhost:8080/api/article_users?username=coloneltcb"
```

## API documentation

When the application is running, API documentation is available at:

- Swagger UI: `http://localhost:8080/swagger-ui/index.html`
- OpenAPI JSON: `http://localhost:8080/v3/api-docs`

The response is a JSON array containing the author's non-empty about text (if found) followed by the available article titles.

## Run with Docker

Make sure Docker is installed and running. From the project root, build the image:

```powershell
docker build -t insight-global .
```

Start the container and map its port `8080` to the host:

```powershell
docker run --rm -p 8080:8080 insight-global
```

The API is then available at `http://localhost:8080/api/article_users?username=coloneltcb`. The container needs internet access to call the upstream JSONMock APIs.

## Run the tests

Run the unit tests from the project root:

```powershell
.\mvnw.cmd test
```

`ArticleUserControllerTest` uses mocked HTTP responses, so the tests do not call the external JSONMock service.
It covers pagination, title fallback, blank values, malformed data, and username matching.

