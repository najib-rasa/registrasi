# Registrasi Student Registration System

## Project Overview

This Spring Boot application provides a student registration system with form validation, captcha protection, and an admin dashboard for managing registration status.

## Features

- Student registration form with validation
- Captcha verification for form submission
- Duplicate email and NIM protection
- Default registration status: `Pending`
- Admin dashboard for reviewing students
- Search by name or NIM
- Verify or reject student applications
- Logout support for admin users
- In-memory H2 database for development

## Technologies Used

- Java 25
- Spring Boot 3.5.14
- Spring MVC
- Spring Data JPA
- Spring Security
- Thymeleaf
- H2 Database
- Bootstrap 5
- Maven

## Installation

1. Clone the repository:
   ```bash
   git clone <repository-url>
   cd registrasi
   ```
2. Build the project with Maven:
   ```bash
   ./mvnw clean package
   ```

## Database Setup

The project is configured to use an in-memory H2 database by default.

- H2 JDBC URL: `jdbc:h2:mem:registrasidb`
- H2 console: `http://localhost:8080/h2-console`
- Default username: `sa`
- Default password: (empty)

### Optional MySQL configuration

If you want to use MySQL, uncomment and update the MySQL section in `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/registrasi_db?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true
spring.datasource.username=root
spring.datasource.password=secret
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
spring.jpa.database-platform=org.hibernate.dialect.MySQL8Dialect
```

## Running the Project

Start the application with:

```bash
./mvnw spring-boot:run
```

Then open the application in your browser:

- Registration page: `http://localhost:8080/register`
- Success page: `http://localhost:8080/success`
- Admin login page: `http://localhost:8080/login`
- H2 console: `http://localhost:8080/h2-console`

## Admin Login Credentials

- Username: `admin`
- Password: `admin123`

## Notes

- The admin dashboard is accessible under `/admin/dashboard` after login.
- The registration form validates name, NIM, email, phone number, date of birth, address, and captcha.
- Verified and rejected statuses are stored in the database and reflected in the dashboard.
