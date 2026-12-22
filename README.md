
# Peer Tutoring Exchange

A Spring Boot REST API application that connects tutors and learners. Users can create tutor profiles, publish tutoring offers, browse available offers, and search using subject or topic tags.

## Technologies Used

- Java 25
- Spring Boot 4.2.0
- Spring Web MVC
- Spring Data JPA
- PostgreSQL
- Maven
- Jakarta Bean Validation
- Postman

## Features

### 1. Tutor Profiles

- Create a tutor profile.
- View all tutor profiles.
- View a tutor profile by ID.
- Update an existing tutor profile.
- Partially update a tutor profile.
- Search tutor profiles by subject tag.

### 2. Tutoring Offers

- Create a tutoring offer.
- View all tutoring offers.
- View an offer by ID.
- Update an existing tutoring offer.
- Partially update a tutoring offer.
- Search offers by topic tag.
- View all offers created by a particular tutor.

## Project Structure

```text
peer-tutoring-exchange/
├── src/
│   └── main/
│       ├── java/
│       │   └── edu/sst/peertutoringexchange/
│       │       ├── controller/
│       │       ├── dto/
│       │       ├── entity/
│       │       ├── repository/
│       │       └── service/
│       └── resources/
│           └── application.properties.example
├── postman/
│   └── Peer-Tutoring-Exchange.postman_collection.json
├── pom.xml
├── mvnw
├── mvnw.cmd
└── README.md
```

## Prerequisites

Make sure you have the following installed:

- Java 25 or compatible JDK
- PostgreSQL
- pgAdmin (optional)
- Git
- Postman (for API testing)

## Database Setup

1. Open PostgreSQL using pgAdmin or the PostgreSQL terminal.
2. Create a database named `peer_tutoring_exchange`.

```sql
CREATE DATABASE peer_tutoring_exchange;
```

3. Configure the database connection in `src/main/resources/application.properties`.

```properties
spring.application.name=peertutoringexchange
server.port=8080

spring.datasource.url=jdbc:postgresql://localhost:5432/peer_tutoring_exchange
spring.datasource.username=YOUR_POSTGRES_USERNAME
spring.datasource.password=YOUR_POSTGRES_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

Replace the username and password with your local PostgreSQL credentials.

**Note:** Do not commit your actual `application.properties` file or database password to GitHub. The example configuration is provided separately.

## Running the Application

Open the project directory in the terminal and run:

```bash
.\mvnw.cmd spring-boot:run
```

The application will start at:

```text
http://localhost:8080
```

## API Endpoints

### Tutor Profile APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/profiles` | Create a tutor profile |
| GET | `/api/profiles` | Get all tutor profiles |
| GET | `/api/profiles/{id}` | Get a profile by ID |
| PUT | `/api/profiles/{id}` | Update a profile |
| PATCH | `/api/profiles/{id}` | Partially update a profile |
| GET | `/api/profiles/search?tag=java` | Search profiles by subject tag |

### Tutoring Offer APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/listings` | Create a tutoring offer |
| GET | `/api/listings` | Get all tutoring offers |
| GET | `/api/listings/{id}` | Get an offer by ID |
| PUT | `/api/listings/{id}` | Update an offer |
| PATCH | `/api/listings/{id}` | Partially update an offer |
| GET | `/api/listings/search?tag=collections` | Search offers by topic tag |
| GET | `/api/listings/by-owner/{ownerId}` | Get offers by tutor ID |

## Sample API Requests

### Create a Tutor Profile

**POST** `/api/profiles`

```json
{
  "name": "Asha Rao",
  "email": "asha@example.test",
  "bio": "Teaches Java to beginners",
  "subjectTags": ["java"]
}
```

### Create a Tutoring Offer

**POST** `/api/listings`

```json
{
  "title": "Java collections practice",
  "description": "Beginner exercises on lists and maps",
  "learnerLevel": "Beginner",
  "topicTags": ["collections"],
  "ownerId": 1
}
```

## API Testing

The API can be tested using Postman.

The Postman collection is available in:

```text
postman/Peer-Tutoring-Exchange.postman_collection.json
```

## HTTP Status Codes

- `200 OK` - Request successful.
- `201 Created` - Resource successfully created.
- `400 Bad Request` - Invalid request data.
- `404 Not Found` - Requested resource not found.
- `409 Conflict` - Resource conflict, such as a duplicate email.

## Author

Lalith

## GitHub Repository

[Peer Tutoring Exchange](https://github.com/Lalith8477/peer-tutoring-exchange)
