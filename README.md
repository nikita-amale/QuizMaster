# QuizMaster – Full Stack Quiz Management System

A full-stack Quiz Management Platform built with **Java, Spring Boot, Next.js, React.js, and PostgreSQL**. The application is designed around three user roles: **Admin, Teacher, and Student**, providing a platform for managing quizzes and supporting online assessments.

## 🚀 Project Overview

QuizMaster is a web-based application that brings quiz management and participation into one platform.

The application follows a separate frontend and backend architecture, with Spring Boot providing REST APIs and Next.js powering the frontend.

### User Roles

- **Admin:** Administrative access and platform management.
- **Teacher:** Teacher-related quiz management functionality.
- **Student:** Student access and quiz participation functionality.

*The available operations for each role depend on the implemented application modules.*

## 🛠️ Technology Stack

### Backend
- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- REST APIs
- Spring Security
- JWT Authentication
- Maven

### Frontend
- Next.js
- React.js
- JavaScript / TypeScript (depending on the application files)
- HTML
- CSS

### Database
- PostgreSQL

### Development Tools
- Eclipse IDE
- Visual Studio Code
- Postman
- Git
- GitHub
- Maven

## 🏗️ Project Architecture

The application is organized into two main modules:

```text
QuizMaster/
│
├── frontend/
│   ├── app/
│   ├── components/
│   ├── hooks/
│   ├── lib/
│   ├── services/
│   ├── store/
│   └── public/
│
├── quizweb/
│   ├── src/
│   │   └── main/
│   │       ├── java/
│   │       │   └── com/nikita/quizweb/
│   │       │       ├── config/
│   │       │       ├── controller/
│   │       │       ├── dto/
│   │       │       ├── entity/
│   │       │       ├── enums/
│   │       │       ├── repository/
│   │       │       ├── security/
│   │       │       ├── service/
│   │       │       └── QuizwebApplication.java
│   │       │
│   │       └── resources/
│   │
│   └── pom.xml
│
├── screenshots/
└── README.md
```

## ⚙️ Backend Architecture

The Spring Boot backend follows a layered architecture:

| Layer | Responsibility |
|---|---|
| Controller | Handles incoming REST API requests |
| Service | Contains business logic |
| Repository | Handles database operations |
| Entity | Represents database entities |
| DTO | Transfers request and response data |
| Security | Handles application security |
| Config | Manages application configuration |
| Enums | Defines predefined application values |

## 🔐 Authentication and Security

The backend includes a security package and JWT configuration.

- JWT-based authentication configuration.
- Token expiration configuration.
- Separate security-related components.
- Role-based application structure for Admin, Teacher, and Student.

## 🗄️ Database Configuration

**Database:** PostgreSQL

**Database Name:** `quizwebdb`

**Default Port:** `5432`

Create the database before starting the backend:

```sql
CREATE DATABASE quizwebdb;
```

Configure your database credentials and JWT secret using environment variables rather than committing sensitive credentials to GitHub.

Example configuration:

```yaml
server:
  port: 8080

spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/quizwebdb
    username: ${DB_USERNAME}
    password: ${DB_PASSWORD}

  jpa:
    hibernate:
      ddl-auto: update
    show-sql: true

jwt:
  secret: ${JWT_SECRET}
  expiration: 86400000
```

## 💻 Installation and Setup

### Prerequisites

Make sure you have installed:

- Java JDK
- Maven
- Node.js and npm
- PostgreSQL
- Git

### 1. Clone the Repository

```bash
git clone https://github.com/nikita-amale/QuizMaster.git
cd QuizMaster
```

### 2. Start the Backend

Navigate to the backend directory:

```bash
cd quizweb
```

Configure your PostgreSQL database and environment variables.

Run the Spring Boot application:

```bash
mvn spring-boot:run
```

Backend runs at:

```text
http://localhost:8080
```

### 3. Start the Frontend

Open another terminal and navigate to the frontend directory:

```bash
cd frontend
```

Install dependencies:

```bash
npm install
```

Start the development server:

```bash
npm run dev
```

Frontend runs at:

```text
http://localhost:3000
```

*The frontend command and port should match the scripts and configuration in your package.json.*

## 📸 Application Screenshots

### Login Page
![Login Page](screenshots/login.png)

### Explore Quizzes
![Explore Quizzes](screenshots/explore-quizes.png)

### Quizzes Page
![Quizzes Page](screenshots/quizes-page.png)

### Join Quiz
![Join Quiz](screenshots/joinquiz.png)

### Join Event
![Join Event](screenshots/join-event.png)

### Events
![Events](screenshots/events.png)

### Students
![Students](screenshots/students.png)

### Student Dashboard
![Student Dashboard](screenshots/students-dashboard.png)

### Teacher Dashboard
![Teacher Dashboard](screenshots/teacher-dashboard.png)
## 🔗 API Documentation

The backend exposes REST APIs through Spring Boot controllers.

API testing can be performed using Postman.

| API Area | Description |
|---|---|
| Authentication | User authentication |
| Admin | Administrative operations |
| Teacher | Teacher-related operations |
| Student | Student-related operations |
| Quiz | Quiz-related operations |

*Refer to the backend controller classes for the exact API endpoints and request formats.*

## 🧪 Testing

Postman can be used to test backend REST APIs, including authentication and application operations.

## 🔮 Future Enhancements

- Enhanced quiz analytics and reporting.
- Improved performance and scalability.
- Additional assessment and quiz-management features.
- Enhanced user experience and dashboard functionality.

## 👨‍💻 Author

**Nikita Amale**

- GitHub: [nikita-amale](https://github.com/nikita-amale)
- LinkedIn: [Nikita Amale](https://www.linkedin.com/in/nikita-amale-343606251/)

---

⭐ If you find this project useful, consider giving it a star!
