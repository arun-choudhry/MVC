# StudentSpringMVC

A Java web application for student records and role-based dashboards. It uses Spring MVC for request handling, JSP for views, Hibernate for persistence, and MySQL as its database.

## Features

- Login and logout
- Separate admin and student dashboards
- Student and user entities linked with a one-to-one relationship
- Hibernate schema updates for the mapped entities

## Technology

- Java 8
- Maven
- Spring MVC 5.3
- Hibernate 5.6
- MySQL 8
- JSP and Servlet API 4 (`javax.*`)

## Prerequisites

- JDK 8 or later
- Maven 3.6 or later
- MySQL 8
- A Servlet 4-compatible container, such as Apache Tomcat 9

## Setup

1. Create the application database in MySQL:

   ```sql
   CREATE DATABASE studentdb;
   ```

2. Configure the connection in `src/main/resources/hibernate.cfg.xml`. Set the JDBC URL, database username, and password for your local MySQL instance. Do not commit real database credentials to source control; use a secrets manager or environment-specific configuration for shared deployments.

3. Build the WAR:

   ```bash
   mvn clean package
   ```

4. Deploy `target/StudentSpringMVC.war` to Tomcat 9. Start Tomcat and open:

   ```text
   http://localhost:8080/StudentSpringMVC/Login
   ```

Hibernate is configured with `hbm2ddl.auto=update`, so it creates or updates the mapped tables when the application connects. Ensure the configured database exists and the MySQL account has appropriate permissions.

## Routes

| Method | Path | Purpose |
| --- | --- | --- |
| GET | `/Login` | Display the login page |
| POST | `/Login` | Authenticate a user |
| GET | `/Logout` | End the current session |
| GET | `/Admin/Dashboard` | Open the admin dashboard for an authenticated admin |
| GET | `/Student/Dashboard` | Open the student dashboard for an authenticated student |

Users need a matching record in the database with role `ROLE_ADMIN` or `ROLE_STUDENT` to reach the corresponding dashboard. The application currently authenticates against the stored password value directly; do not use real or reused passwords with this implementation.

## Project layout

- `src/main/java/com/cdac/controller/` — Spring MVC controllers
- `src/main/java/com/cdac/dao/` — Hibernate data access
- `src/main/java/com/cdac/model/` — JPA entity classes
- `src/main/resources/hibernate.cfg.xml` — Hibernate and MySQL configuration
- `src/main/webapp/WEB-INF/views/` — JSP views

## Tests

Run the Maven test suite with:

```bash
mvn test
```
