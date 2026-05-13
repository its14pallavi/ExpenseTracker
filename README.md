Expense Tracker

A full-stack Expense Tracker web application built using Spring Boot
, MySQL
, HTML, CSS, and JavaScript.
The application helps users manage their personal finances by tracking income and expenses, viewing transaction history, and monitoring their balance in real time.

Features
User Authentication
User registration
Secure login functionality
Unique username and email validation
Transaction Management
Add income and expense transactions
Store transaction history in database
Categorize and manage financial records
View current balance
Track total income
Track total expenses
Dynamic transaction updates
Backend Features
RESTful APIs using Spring Boot
Layered architecture (Controller, Service, Repository)
Database integration with Spring Data JPA
Hibernate ORM support
Frontend Features
Responsive UI using HTML, CSS, and JavaScript
Interactive forms and transaction handling
Real-time updates on transactions and balances
Tech Stack
Technology	Usage
Java	Backend Development
Spring Boot	REST API Framework
Spring Data JPA	Database Operations
MySQL	Database
Hibernate	ORM
HTML	Frontend Structure
CSS	Styling
JavaScript	Frontend Logic
Maven	Build Tool
Project Structure
ExpenseTracker
│
├── backend
│   ├── controller
│   ├── service
│   ├── repository
│   ├── model
│   └── resources
│
├── frontend
│   ├── html
│   ├── css
│   └── js
│
└── README.md
Installation & Setup
1. Clone the Repository
git clone https://github.com/its14pallavi/ExpenseTracker.git
2. Configure MySQL Database

Open MySQL Workbench
 and run:

CREATE DATABASE expensetracker;
3. Configure Backend

Update application.properties:

spring.datasource.url=jdbc:mysql://localhost:3306/expensetracker
spring.datasource.username=root
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
4. Run Spring Boot Application

Run the application from IntelliJ IDEA or using Maven:

mvn spring-boot:run

Backend runs on:

http://localhost:8080
5. Run Frontend

Open frontend files in browser
OR use Live Server extension in VS Code.

API Endpoints
User APIs
Method	Endpoint	Description
POST	/ExpTrack/register	Register new user
POST	/ExpTrack/login	User login
Sample Request
Register User
{
  "username": "pallavi",
  "email": "pallavi@gmail.com",
  "password": "1234"
}
Future Enhancements
JWT Authentication
Expense categories
Monthly analytics
Charts and graphs
Export transactions
Cloud deployment
Mobile responsive dashboard
Screenshots

Add project screenshots here

Deployment

Frontend can be deployed on:

Netlify
Vercel

Backend can be deployed on:

Render
Railway
Contributing

Contributions are welcome!
Feel free to fork the repository and submit pull requests.

Author

Developed by Pallavi Disale 🚀
