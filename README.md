# NLQ AI Database System

A **Natural Language Query (NLQ) system** that allows users to ask questions in plain English and automatically converts them into SQL queries using a **local Large Language Model (LLM)**. The generated SQL is executed on a MySQL database and the results are returned to the user.

This system runs **completely offline** using a local AI model via Ollama.

---

## Overview

Traditional databases require users to know SQL to retrieve data. This project removes that barrier by allowing users to interact with the database using natural language.

Example:

User question:

```
Show temperature values for device A1
```

Generated SQL:

```
SELECT temperature FROM device_data WHERE device_id = 'A1';
```

The SQL query is then executed on the database and results are displayed.

---

## Architecture

```
User Question
      ↓
Java Spring Boot Application
      ↓
Ollama (Local LLM - Gemma 2B)
      ↓
SQL Query Generation
      ↓
MySQL Database
      ↓
Query Execution
      ↓
Results Displayed in Console
```

---

## Features

* Natural language to SQL conversion
* Runs fully offline using a local LLM
* Automatic database schema detection
* SQL execution on MySQL
* Markdown cleanup for LLM output
* Basic SQL safety checks (SELECT-only execution)
* Console-based interaction

---

## Tech Stack

* **Java (Spring Boot)** – Backend application
* **MySQL** – Database
* **Ollama** – Local LLM runtime
* **Gemma 2B** – Language model used for SQL generation
* **Maven** – Build tool

---

## Project Structure

```
src/main/java/com/nlqai
│
├── NlqaiApplication.java   # Main application entry point
│
└── service
    ├── GemmaService.java  # Handles communication with Ollama
    └── NLQService.java    # NLQ processing and SQL execution
```

---

## Database Schema Example

Example table used in the system:

```
Table: device_data

Columns:
- device_id (VARCHAR)
- timestamp (DATETIME)
- temperature (FLOAT)
```

Example records:

| device_id | timestamp           | temperature |
| --------- | ------------------- | ----------- |
| A1        | 2026-02-16 10:00:00 | 32.5        |
| A1        | 2026-02-16 12:00:00 | 34.2        |
| B1        | 2026-02-16 09:00:00 | 29.1        |

---

## Installation

### 1. Install MySQL

Create the database and table:

```
CREATE DATABASE nlq_ai;

USE nlq_ai;

CREATE TABLE device_data (
    device_id VARCHAR(20),
    timestamp DATETIME,
    temperature FLOAT
);
```

Insert sample data:

```
INSERT INTO device_data VALUES
('A1','2026-02-16 10:00:00',32.5),
('A1','2026-02-16 12:00:00',34.2),
('B1','2026-02-16 09:00:00',29.1);
```

---

### 2. Install Ollama

Download Ollama:

https://ollama.com

Install the Gemma model:

```
ollama pull gemma:2b
```

Start Ollama:

```
ollama run gemma:2b
```

---

### 3. Run the Application

Clone the repository:

```
git clone https://github.com/YOUR_USERNAME/nlq-ai-database.git
```

Navigate to the project folder:

```
cd nlq-ai-database
```

Run the application:

```
./mvnw spring-boot:run
```

---

## Usage

Once the application starts, you can ask questions directly in the console.

Example queries:

```
Show all records from device_data
```

```
Show temperature values for device A1
```

```
Show timestamps and temperature for device A1
```

The system will generate SQL automatically and return the results.

---

## Example Execution

User input:

```
Show temperature values for device A1
```

Generated SQL:

```
SELECT temperature
FROM device_data
WHERE device_id = 'A1';
```

Output:

```
temperature: 32.5
temperature: 34.2
```

---

## Future Improvements

* Multi-table query support
* Web-based user interface
* Chat-style conversational queries
* SQL validation and correction layer
* Query explanation system
* Context-aware follow-up questions

---

## License

This project is open-source and available under the MIT License.

---

## Author

Developed as a Natural Language Query system using Java, MySQL, and local LLMs.
