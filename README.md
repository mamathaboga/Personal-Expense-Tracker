# Personal Expense Tracker

## Project Overview
Personal Expense Tracker is a console-based Java application that helps users manage their daily expenses. It uses JDBC to connect Java with a MySQL database and performs CRUD operations to store and manage expense records.

## Features
- Add new expenses
- View all expenses
- Update existing expenses
- Delete expenses
- Calculate total expenses
- Generate category-wise expense reports
- Search expenses by ID
- Generate monthly expense reports
- Input validation for user entries
- Secure separation of database credentials using a properties file

## Technologies Used
- Java
- JDBC (Java Database Connectivity)
- MySQL
- MySQL Connector/J
- SQL
- Visual Studio Code

## Database Structure

**Database:** `expense_db`

**Table:** `expenses`

| Column | Description |
|---|---|
| id | Unique expense ID (Auto Increment) |
| name | Expense name |
| amount | Expense amount |
| category | Expense category |
| expense_date | Date of expense |

## Project Structure

```text
JDBC-PRACTICE/
├── .gitignore
├── README.md
├── db.properties
├── lib/
│   └── mysql-connector-j-26.10.0.jar
├── src/
│   ├── DBConnection.java
│   ├── InsertExpense.java
│   ├── DisplayExpenses.java
│   ├── UpdateExpense.java
│   ├── DeleteExpense.java
│   └── ExpenseTracker.java
└── out/
```

## Setup and Execution

1. Install Java JDK and MySQL.
2. Create a MySQL database named `expense_db`.
3. Create the `expenses` table with the required columns.
4. Configure database credentials in your local `db.properties` file.
5. Place MySQL Connector/J inside the `lib` folder.
6. Open the project folder in VS Code.

### Compile

```powershell
javac -cp ".\lib\mysql-connector-j-26.10.0.jar" -d .\out .\src\*.java
```

### Run

```powershell
java -cp ".\out;.\lib\mysql-connector-j-26.10.0.jar" ExpenseTracker
```

## Security
Database credentials are stored in a local `db.properties` file. This file is excluded from Git tracking using `.gitignore` to prevent sensitive information from being uploaded.

## Learning Outcomes
- Understanding JDBC connectivity
- Performing CRUD operations using PreparedStatement
- Executing SQL queries from Java
- Working with MySQL databases
- Using try-with-resources for resource management
- Implementing input validation and exception handling
