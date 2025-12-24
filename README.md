User Management & Job Portal Backend

A Spring Boot REST API with JWT authentication, MySQL database, and Job Management module.
This project allows users to register, login securely, and manage job postings.

Tech Stack:
Java 17
Spring Boot
Spring Security
JWT (JSON Web Token)
MySQL
JPA & Hibernate
Swagger UI
Maven

Features:
User Registration
User Login with JWT Token
Secured APIs
Job Creation & Listing
One-to-Many relationship (User → Jobs)
Swagger API Documentation

Authentication Flow:
User logs in using email & password
Server returns a JWT token
Client sends token in Authorization header
Secured APIs allow access only with valid token
API Testing (Swagger)

Open in browser:
http://localhost:8080/swagger-ui/index.html

Sample APIs:

POST /api/users/register
POST /api/users/login
GET /api/users
POST /api/jobs
GET /api/jobs

Database:
MySQL database with tables:
users
jobs
jobs.user_id is a foreign key to users.id.

How to Run:
Clone the repository
Create MySQL database:
   user_management_db
Update application.properties
Run Spring Boot application
Open Swagger UI


Author:
Mohammed Abdulla
Java & Spring Boot Backend Developer
