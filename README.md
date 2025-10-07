# Student Record Management - Spring Boot REST API

This is a backend REST API for a Student Record Management system, built with Spring Boot, Spring Security, and MySQL.

## Features

- Secure REST APIs for CRUD (Create, Read, Update, Delete) operations for student records.
- User authentication using Spring Security (In-Memory Basic Auth).
- Automatic calculation of Percentage and Division based on marks in 5 subjects.
- Backend validation for all input fields.

## Tech Stack

- **Framework**: Spring Boot
- **Language**: Java 17
- **Database**: MySQL
- **Security**: Spring Security
- **Build Tool**: Maven

---

## Setup and Installation

Follow these steps to get the application running on your local machine.

### 1. Prerequisites

- Java Development Kit (JDK) 17 or later
- Apache Maven
- MySQL Server
- Postman or any API testing tool

### 2. Database Setup

- Open MySQL Workbench or your preferred SQL client.
- Create a new database (schema) for the project.
  ```sql
  CREATE SCHEMA `student_db`;
Important: Open the src/main/resources/application.properties file and update the following properties with your MySQL database URL, username, and password.
code
Properties
spring.datasource.url=jdbc:mysql://localhost:3306/student_db
spring.datasource.username=your_mysql_username
spring.datasource.password=your_mysql_password
3. Running the Application
Clone this repository to your local machine.
Open the project in your IDE (like Spring Tool Suite 4 or IntelliJ IDEA).
The IDE will automatically resolve the Maven dependencies.
Run the StudentRecordManagementApplication.java file to start the server.
The application will start on http://localhost:8080.
API Endpoints and Usage
All endpoints under /api/students/ require Basic Authentication.
Sample Credentials:
Username: user
Password: password
1. Create a New Student
Method: POST
URL: http://localhost:8080/api/students
Body (JSON):
code
JSON
{
    "name": "Rohan Sharma",
    "age": 20,
    "marks1": 75,
    "marks2": 80,
    "marks3": 85,
    "marks4": 90,
    "marks5": 95
}
cURL Example:
code
Bash
curl --location --request POST 'http://localhost:8080/api/students' \
--header 'Content-Type: application/json' \
--user 'user:password' \
--data-raw '{
    "name": "Rohan Sharma",
    "age": 20,
    "marks1": 75,
    "marks2": 80,
    "marks3": 85,
    "marks4": 90,
    "marks5": 95
}'
2. Get All Students
Method: GET
URL: http://localhost:8080/api/students
cURL Example:
code
Bash
curl --location --request GET 'http://localhost:8080/api/students' \
--user 'user:password'
3. Update an Existing Student
Method: PUT
URL: http://localhost:8080/api/students/{id} (Replace {id} with student's ID, e.g., /api/students/1)
Body (JSON):
code
JSON
{
    "name": "Rohan Kumar Sharma",
    "age": 21,
    "marks1": 80,
    "marks2": 82,
    "marks3": 84,
    "marks4": 86,
    "marks5": 88
}
cURL Example:
code
Bash
curl --location --request PUT 'http://localhost:8080/api/students/1' \
--header 'Content-Type: application/json' \
--user 'user:password' \
--data-raw '{
    "name": "Rohan Kumar Sharma",
    "age": 21,
    "marks1": 80,
    "marks2": 82,
    "marks3": 84,
    "marks4": 86,
    "marks5": 88
}'
4. Delete a Student
Method: DELETE
URL: http://localhost:8080/api/students/{id} (Replace {id} with student's ID)
cURL Example:
code
Bash
curl --location --request DELETE 'http://localhost:8080/api/students/1' \
--user 'user:password'