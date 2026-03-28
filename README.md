# User Management System - A full-stack web application built using Spring Boot and React

## Features

- CRUD Operations on Users
- RESTful API Design
- Validation (unique email & username for users)
- Global Exception Handling
- Environment-based Configuration (No hardcoded credentials)
- Frontend Integration with React
- API Testing with Postman

## Tech Stack

- Java
- Spring Boot 
- Spring Data JPA
- MySQL Database
- Maven
- React
- Axios (for API calls)
- React Router (for navigation)

## Screenshots

| Home Page | Register User | Update User |
|----------|--------------|----------------|
| ![Home](./assets/home.png) | ![Add](./assets/register.png) | ![Update](./assets/update.png) |


## Configure Environment Variables before running

```
DB_URL=jdbc:mysql://localhost:3306/dcbapp
DB_USERNAME=your_username
DB_PASSWORD=your_password
```

## Run Project

1. Clone the repository
2. Open in IntelliJ / any IDE
3. Set environment variables (above)
4. Run the backend: ```bash  mvn spring-boot:run ```
5. Run The frontend: ```bash cd Frontend npm install npm run dev```

## Author

Punit Raj



