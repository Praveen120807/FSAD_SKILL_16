# Skill-16: Student CRUD API Documentation with Swagger

This project provides a full Student CRUD backend using Spring Boot and OpenAPI/Swagger UI.

## Features

- Student CRUD REST APIs:
  - `POST /students`
  - `GET /students`
  - `GET /students/{id}`
  - `PUT /students/{id}`
  - `DELETE /students/{id}`
- Swagger/OpenAPI integration using `springdoc-openapi`
- Schema/model documentation for Student fields:
  - `id`
  - `name`
  - `email`
  - `course`
- Validation with clear validation error messages
- Documented success and error responses with examples

## Swagger URLs

After running the app, open either:

- `http://localhost:8080/swagger-ui.html`
- `http://localhost:8080/swagger-ui/index.html`

OpenAPI JSON:

- `http://localhost:8080/v3/api-docs`

## Run and Build

```bash
mvn clean package
mvn spring-boot:run
```

If Maven is not installed globally, install Maven or use a Maven wrapper (`mvnw`) if available.

## Swagger UI Testing Checklist

Use Swagger UI to test:

1. Add student (`POST /students`)
2. View all students (`GET /students`)
3. Update student (`PUT /students/{id}`)
4. Delete student (`DELETE /students/{id}`)
5. Invalid ID handling (example `GET /students/999` returns 404)

## Sample Request Body

```json
{
  "name": "Ravi Kumar",
  "email": "ravi.kumar@example.com",
  "course": "Full Stack Development"
}
```

## Viva Questions (Short Answers)

1. **What is Swagger/OpenAPI used for in backend applications?**  
   It documents REST APIs in a standard format so developers can understand endpoints, payloads, responses, and errors.

2. **How does Swagger help developers and testers?**  
   It provides interactive API docs where they can inspect contracts and test endpoints directly in the browser.

3. **What is the importance of schema/model documentation?**  
   It clearly defines data structure, required fields, and field formats, reducing integration mistakes.

4. **How can we test CRUD endpoints directly through Swagger UI?**  
   Open Swagger UI, expand an endpoint, click "Try it out", enter request data/path params, and execute to view responses.

5. **Can Swagger UI show both error responses and success responses?**  
   Yes. Response codes and response schemas can be documented for both success and error scenarios.
