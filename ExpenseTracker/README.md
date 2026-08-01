# Smart Expense Tracker API

## Overview

The Smart Expense Tracker API is a RESTful web service built using Java and Spring Boot. It allows users to manage their personal expenses by adding, viewing, filtering, calculating total expenses, and deleting expenses. The application stores data in memory using a Java `ArrayList`, as allowed by the assignment requirements.

## Technologies Used

* Java 17
* Spring Boot
* Maven
* Lombok
* Jakarta Validation
* Postman (for API testing)

## Features

* Add a new expense
* View all expenses
* Filter expenses by category
* Calculate total expenses
* Calculate total expenses by category
* Delete an expense
* Search expenses by title (Bonus Feature)
* Input validation using Jakarta Validation
* Global exception handling

## Project Structure

```text
ExpenseTracker/
├── README.md
├── AI_NOTES.md
├── pom.xml
├── src/
│   ├── main/
│   └── test/
```

## Prerequisites

* Java 17 or later
* Apache Maven
* Git

## Installation

Clone the repository:

```bash
git clone https://github.com/Yashaswini-TP/ExpenseTracker.git
```

Navigate to the project folder:

```bash
cd ExpenseTracker
```

Install dependencies and build the project:

```bash
mvn clean install
```

## Run the Application

Start the Spring Boot application:

```bash
mvn spring-boot:run
```

The application runs on:

```text
http://localhost:8086
```

## Testing

The REST API endpoints were manually tested using Postman.

To verify that the project builds successfully:

```bash
mvn clean install
```

## API Endpoints

* **POST** `/expenses` – Add a new expense.
* **GET** `/expenses` – View all expenses.
* **GET** `/expenses/category/{category}` – Filter expenses by category.
* **GET** `/expenses/total` – Calculate total expenses.
* **GET** `/expenses/total/{category}` – Calculate total expenses by category.
* **DELETE** `/expenses/{id}` – Delete an expense by ID.
* **GET** `/expenses/search?keyword=value` – Search expenses by title (Bonus Feature).

## Sample Request

**POST** `/expenses`

```json
{
  "id": 1,
  "title": "Lunch",
  "amount": 250,
  "category": "Food",
  "date": "2026-07-31"
}
```

## Notes

* Data is stored in memory using a Java `ArrayList`.
* No external database is used.
* All data is cleared whenever the application is restarted.
* Input validation is implemented using Jakarta Validation.
* Validation errors are handled using a global exception handler.

## Author

**Yashaswini T P**
