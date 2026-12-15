# DevConnect API - Lab 01

**Group:** Group B

Spring Boot REST API for managing developers and projects.

## Prerequisites

- JDK 17
- Apache Maven (the Maven Wrapper is included)
- PostgreSQL 17 or a compatible PostgreSQL installation

## Technologies

- Java 17
- Spring Boot 4.1.2
- Spring Data JPA / Hibernate
- PostgreSQL JDBC
- Maven

## Database setup

Create the database:

```sql
CREATE DATABASE devconnect;
```

The application uses the `postgres` account by default. Set credentials through environment variables; do not commit passwords:

```powershell
$env:DB_URL="jdbc:postgresql://localhost:5432/devconnect?sslmode=disable"
$env:DB_USERNAME="postgres"
$env:DB_PASSWORD="<your-password>"
```

For the persistent Windows user environment, set `DB_PASSWORD` and restart the terminal/IDE. Hibernate is configured with `spring.jpa.hibernate.ddl-auto=update`, so tables persist across restarts.

## Run

```powershell
$env:DB_PASSWORD="<your-password>"
.\mvnw.cmd spring-boot:run
```

The API runs at `http://localhost:8080`.

## Developer endpoints

| Method | Endpoint | Success | Error statuses |
|---|---|---:|---|
| POST | `/api/v1/developers` | 201 | 409 duplicate email or phone |
| GET | `/api/v1/developers` | 200 | - |
| GET | `/api/v1/developers/{id}` | 200 | 404 unknown ID |
| PUT | `/api/v1/developers/{id}` | 200 | 404 unknown ID, 409 duplicate |
| PATCH | `/api/v1/developers/{id}` | 200 | 404 unknown ID, 409 duplicate |
| GET | `/api/v1/developers/search?skill=Java` | 200 | - |

## Project endpoints

| Method | Endpoint | Success | Error statuses |
|---|---|---:|---|
| POST | `/api/v1/projects` | 201 | 404 owner/member missing, 409 duplicate title |
| GET | `/api/v1/projects` | 200 | - |
| GET | `/api/v1/projects/{id}` | 200 | 404 unknown ID |
| PUT | `/api/v1/projects/{id}` | 200 | 404 owner/member/project missing, 409 duplicate title |
| PATCH | `/api/v1/projects/{id}` | 200 | 404 project/owner/member missing, 409 duplicate title |
| GET | `/api/v1/projects/search?skill=Java` | 200 | - |
| GET | `/api/v1/projects/developer/{developerId}` | 200 | 404 unknown developer |

List endpoints and skill searches return `200` with `[]` when no records or matches exist.

## DTO field descriptions

### Developer create

`name`, `email`, `phoneNumber`, `bio`, `city`, `linkedInUrl`, `gitHubUrl`, `yearsOfExperience`, `skills`. `skills` is a list of skill names.

### Developer PUT

`name`, `email`, `phoneNumber`, `bio`, `city`, `linkedInUrl`, `gitHubUrl`, `yearsOfExperience`, `skills`. PUT replaces every updatable field.

### Developer PATCH

The same optional fields as PUT. Wrapper types allow omission; when a field is supplied with `null`, it is treated as omitted and remains unchanged.

### Developer response

`id`, `name`, `email`, `phoneNumber`, `bio`, `city`, `linkedInUrl`, `githubUrl`, `yearsOfExperience`, `skills`, `createdAt`, `updatedAt`.

### Project create and PUT

`title`, `description`, `status`, `ownerId`, `memberIds`. Valid statuses are `OPEN`, `IN_PROGRESS`, `COMPLETED`, and `CANCELLED`.

### Project PATCH

The same fields as PUT. Omitted or explicitly `null` fields remain unchanged. `memberIds` is replaced when it contains a non-null list; an empty list removes all memberships.

### Project response

`id`, `title`, `description`, `status`, `ownerId`, `memberIds`, `createdAt`, `updatedAt`.

## PATCH null handling

For both modules, explicit `null` is treated the same as an omitted field: no field is changed. For example, `"city": null` does not clear the city. To replace an entire project member list, use `"memberIds": []`; PUT with `memberIds: null` is normalized to an empty list.

## Checks performed

- `mvnw.cmd -DskipTests compile`
- PostgreSQL datasource connection through Maven tests
- Spring JPA schema initialization and persistence startup
- Project and Developer module compilation

The repository includes `postman/DevConnect.postman_collection.json` for create, list, get, PUT, PATCH, search, unknown-ID, duplicate, and developer-project requests.

## Incomplete work / known issues

None.

## Git commands

Create your own repository on GitHub, then run:

```powershell
git remote set-url origin <my-repo-url>
git add .
git commit -m "Complete Developer and Project modules"
git push -u origin main
```

Do not push with this environment's credentials or secrets.
