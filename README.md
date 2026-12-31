# Library Management System

A console-based Library Management System developed using Java, JDBC, and MySQL.

## Features

- Add new books
- Register users
- Display books
- Issue books to users
- Return issued books

## Technologies Used

- Java
- JDBC (Java Database Connectivity)
- MySQL
- Maven
- IntelliJ IDEA

## Prerequisites

Before running this project, make sure you have installed:

- Java JDK (compatible with the project configuration)
- MySQL Server
- IntelliJ IDEA or another Java IDE
- Maven
- Java JDK 25 or later

## Database Setup

1. Start your MySQL server.
2. Open MySQL Workbench or your MySQL client.
3. Create the database:

```sql
CREATE DATABASE library_system;
```

4. Configure the following environment variables:

| Variable | Description |
|---|---|
| `DB_URL` | `jdbc:mysql://localhost:3306/library_system` |
| `DB_USERNAME` | Your MySQL username |
| `DB_PASSWORD` | Your MySQL password |

For security, configure database credentials using environment variables. Never commit actual credentials to the repository.

## How to Run

1. Clone this repository.
2. Open the project in IntelliJ IDEA as a Maven project.
3. Make sure the MySQL database is running.
4. Configure the required environment variables in your run configuration.
5. Build the project using Maven.
6. Run the `Main.java` class.

## Project Status

This project is built as a learning project to practise Java, JDBC, and relational database operations.