📌 Project Overview

This project is a Spring Boot–based Rule Engine API developed as part of the Leadicon Technologies Pvt Ltd – Backend Developer Assignment.

The application allows users to define dynamic business rules and evaluate transactions against those rules at runtime, without using hardcoded logic or a database.

Rules are stored in memory and evaluated dynamically using Java’s scripting capabilities.


🎯 Objective

To build a REST API that:

Accepts dynamic rules

Evaluates transactions against those rules

Returns transactions that match at least one rule


🛠️ Tech Stack

Java 17+

Spring Boot 3.x

Maven

Java ScriptEngine (JavaScript)

REST APIs

In-memory storage (No database)

⚙️ Key Features

Dynamic rule evaluation (no if-else conditions)

In-memory rule storage

RESTful API design

Clean, modular code

Proper error handling

🚀 API Endpoints

POST /rules
Stores a list of dynamic rules.

POST /evaluate
Evaluates transactions against all active rules and returns matching transactions.

GET /rules (optional)
Returns all currently active rules.
