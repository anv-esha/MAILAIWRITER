# AI Email Writer

AI-powered Email Writer Web Application built using Java, JSP, Servlets, JDBC, MySQL, and Gemini API.

## Features

- User Registration and Login
- Session-based Authentication
- AI-powered Email Generation
- Email History Storage
- MySQL Database Integration
- Responsive UI using CSS
- Dynamic JSP Pages

## Technologies Used

- Java
- JSP
- Servlets
- JDBC
- MySQL
- HTML
- CSS
- Gemini API
- Maven
- Tomcat Server

## Project Structure

- Frontend using JSP and CSS
- Backend using Java Servlets
- Database connectivity using JDBC
- AI integration using Gemini API and JSON parsing

## Database

Create database:

```sql
CREATE DATABASE mailaiwriter;
```

### Users Table

```sql
CREATE TABLE users (
    id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(100),
    email VARCHAR(100),
    password VARCHAR(100)
);
```

### Email History Table

```sql
CREATE TABLE email_history (
    id INT PRIMARY KEY AUTO_INCREMENT,
    userid INT,
    purpose VARCHAR(255),
    tone VARCHAR(100),
    generated_email TEXT
);
```

## How To Run

1. Clone repository
2. Open project in IntelliJ IDEA
3. Configure MySQL database
4. Add your API key in `GeminiService.java`
5. Run project using Tomcat Server

## AI Integration

The application integrates with Gemini API using HTTP requests and JSON parsing to dynamically generate professional emails.

## Author

Anvesha Gupta