A RESTful Quiz Management System built using Spring Boot. The application allows users to register, login, create quizzes, fetch quiz questions, and submit
answers securely and Give Result.

##Features:-
-----------------
User Registration
User Login
Spring Security Authentication
JWT Authentication
Role-Based Authorization (ADMIN, USER)
Quiz Creation
Fetch Quiz Questions
Submit Quiz Answers
Input Validation using @Valid
Password Encryption using BCrypt
MySQL Database Integration
REST APIs

##Technologies Used:-
-------------------------
Java 21
Spring Boot
Spring Security
JWT
Spring Data JPA
Hibernate
MySQL
Maven
Postman
Git & GitHub

##Project Structure:-
--------------------------
src
├── controller
├── service
├── repository
├── entity
├── security
├── dto
└── exception

## API Endpoints:-
--------------------------
-> Authentication
-----------------------------------------------------------------------
| Method    |	        Endpoint               |	      Description     |
-----------------------------------------------------------------------
| POST       |	     /auth/register            |        Register User |
| POST	     |        auth/login	             |         Login User   |
-----------------------------------------------------------------------

##Security Features:-
---------------------------------
JWT Token Authentication
Stateless Session Management
BCrypt Password Encoding
Role-Based Access Control ->(USER,ADMIN)
Protected APIs
Database

MySQL is used as the database and Hibernate is used as the JPA implementation.

## Configuration:-
--------------------------------
spring.datasource.url=jdbc:mysql://localhost:3306/quizdb
spring.datasource.username=root
spring.datasource.password=******
spring.jpa.hibernate.ddl-auto=update

## Testing:-
----------------------------
Use Postman to test the APIs.

## Screenshots:-
------------------------------
->Register User(POST - http://localhost:8080/auth/register)
<img width="1455" height="672" alt="register" src="https://github.com/user-attachments/assets/123ac110-9744-482d-809e-1520ccebe6e6" />

->Login User (POST - http://localhost:8080/auth/login)
<img width="1452" height="687" alt="login" src="https://github.com/user-attachments/assets/ce5876c0-94b2-4474-9ddc-837642ff58d7" />

->Create Quiz (POST - http://localhost:8080/quiz/create?category=Java&numQ=5&title=Java Quiz)
<img width="1457" height="730" alt="create_quiz" src="https://github.com/user-attachments/assets/50cc1ce6-346e-44a2-b7ef-20d3df178683" />

->Get Quiz Questions
<img width="1450" height="987" alt="get_Quiz" src="https://github.com/user-attachments/assets/b8ad1b89-10ee-4636-a21b-da160e0bbadc" />

->Submit Quiz
<img width="1457" height="802" alt="sumbit_Answer" src="https://github.com/user-attachments/assets/883277ea-6082-4863-9e46-8299bb8864b8" />


##Future Enhancements:-
----------------------------------
Refresh Token Support
Swagger Documentation
Global Exception Handling
Unit Testing (JUnit)
Docker Deployment
