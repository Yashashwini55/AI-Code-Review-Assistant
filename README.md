# AI Code Review Assistant

An AI-powered web application that analyzes Java source code and provides intelligent code review suggestions using Google Gemini AI.

## 📌 About the Project

AI Code Review Assistant is a web-based application developed to analyze source code and provide intelligent code review suggestions using Artificial Intelligence.

The application allows users to submit source code in Java and receive automated feedback about programming errors, code quality, security vulnerabilities, coding standards, and possible improvements.

It combines Java compiler-based validation, static code analysis, and Google Gemini AI to provide detailed code review reports. Users can register, log in, submit code for analysis, and view their previous code reviews through a dashboard.

The main objective of this project is to help developers identify coding mistakes, improve code quality, understand programming best practices, and write cleaner and more secure code.

## ✨ Key Features

- User registration and login authentication.
- Secure user authentication using JWT.
- Submit Java source code for review.
- Java compiler integration for syntax validation.
- Static code analysis.
- AI-powered code review using Google Gemini.
- Identification of potential bugs and security issues.
- Suggestions for improving code quality.
- Detailed code review reports.
- Review history and dashboard.
- PostgreSQL database integration.
- Deployed frontend and backend applications.

## 🛠️ Technologies Used

### Frontend

- React.js
- JavaScript
- HTML5
- CSS3
- Axios
- React Router DOM
- Vite

### Backend

- Java 21
- Spring Boot
- Spring Data JPA
- Spring Security
- REST APIs
- Maven
- Java Compiler API
- JWT Authentication

### Database

- PostgreSQL

### Artificial Intelligence

- Google Gemini API

### Tools and Deployment

- Visual Studio Code
- Git and GitHub
- Postman
- Docker
- Render – Backend Hosting
- Vercel – Frontend Hosting

## ⚙️ Project Workflow

1. User registers or logs into the application.
2. User submits Java source code for review.
3. Backend receives the code through REST APIs.
4. Java Compiler API checks Java compilation errors.
5. Static analysis identifies potential code quality and security issues.
6. Google Gemini AI generates detailed review suggestions.
7. The review result is stored in PostgreSQL.
8. Users can view their reports and previous reviews from the dashboard.

## 🏗️ System Architecture

The application follows a frontend-backend architecture.

```text
             USER
               |
               v
       REACT FRONTEND
               |
               v
        REST API REQUEST
               |
               v
       SPRING BOOT BACKEND
               |
       +-------+-------+
       |       |       |
       v       v       v
    JAVA    STATIC   GEMINI
  COMPILER  ANALYSIS   AI
       |       |       |
       +-------+-------+
               |
               v
       REVIEW GENERATION
               |
               v
       POSTGRESQL DATABASE
               |
               v
       REVIEW DASHBOARD
```

## 📁 Project Structure

```text
AI-Code-Review-Assistant/
│
├── backend/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/
│   │   │   │   └── com/codereview/aicodereview/
│   │   │   │       ├── controller/
│   │   │   │       ├── service/
│   │   │   │       ├── repository/
│   │   │   │       ├── entity/
│   │   │   │       ├── dto/
│   │   │   │       └── security/
│   │   │   └── resources/
│   │   └── test/
│   ├── Dockerfile
│   └── pom.xml
│
├── frontend/
│   ├── src/
│   │   ├── components/
│   │   ├── pages/
│   │   ├── assets/
│   │   └── api.js
│   ├── public/
│   └── package.json
│
└── README.md
```

## 🌐 Live Demo

- **Frontend:** [https://ai-code-review-assistant-virid.vercel.app/](https://ai-code-review-assistant-r3snsxqli-yashashwini55.vercel.app/login)
- **Backend:** [https://ai-code-review-backend-eseo.onrender.com/](https://ai-code-review-backend-eseo.onrender.com)
- **Backend Health Check:** https://ai-code-review-backend-eseo.onrender.com/health
- **GitHub Repository:** https://github.com/Yashashwini55/AI-Code-Review-Assistant
- **Documentation:**[https://docs.google.com/document/d/1Pn6u7zZeOSCL5wj-dH-y_sv6s1FwenEl/edit?usp=sharing&ouid=102877757031382362921&rtpof=true&sd=true](https://docs.google.com/document/d/14_kvEOM1ZiFikw0tEwhVDZvUvQRjTX_w/edit?usp=sharing&ouid=102877757031382362921&rtpof=true&sd=true)
- **PDF:[**https://drive.google.com/file/d/1TyaL9zmmaaGc-eMVlTWfzbuJDuo6-IOG/view?usp=sharing](https://drive.google.com/file/d/1TyaL9zmmaaGc-eMVlTWfzbuJDuo6-IOG/view?usp=sharing)
  

## 📸 Screenshots

Screenshots of the application can be added here to demonstrate the user interface and main features.

Suggested screenshots:

1. Login Page
2. Registration Page
3. Dashboard
4. Code Submission Page
5. AI Code Review Results
6. Review History Page

## 💻 Running the Project Locally

### Prerequisites

Install the following software:

- Java 21 or later
- Node.js and npm
- PostgreSQL
- Maven

### 1. Clone the Repository

```bash
git clone https://github.com/Yashashwini55/AI-Code-Review-Assistant.git
cd AI-Code-Review-Assistant
```

### 2. Configure the Database

Create a PostgreSQL database named:

```sql
CREATE DATABASE ai_code_review_db;
```

Configure the database URL, username and password in your local Spring Boot configuration.

Set the required Gemini API key and JWT secret securely using environment variables or local configuration.

Do not upload passwords, API keys or other secrets to GitHub.

### 3. Start the Backend

Open the backend directory:

```bash
cd backend
```

On Windows PowerShell, run:

```powershell
.\mvnw.cmd spring-boot:run "-Dspring-boot.run.profiles=local"
```

The backend will run at:

http://localhost:8080

### 4. Start the Frontend

Open another terminal and navigate to the frontend directory:

```bash
cd frontend
npm install
npm run dev
```

The frontend will run at:

http://localhost:5173

## 🔐 Security

- JWT-based authentication.
- Password hashing using BCrypt.
- Protected authentication-related operations.
- Environment-based configuration for sensitive credentials.
- CORS configuration for frontend-backend communication.

## 🎯 Project Objective

To develop an intelligent code review platform that combines traditional code validation with AI-powered analysis,
