# Virtusa Assignment Projects

Three evaluation projects built for the Virtusa internship assessment. Each project is standalone and covers a different technology domain.

---

## Projects Overview

| # | Folder | Technology | Description |
|---|--------|------------|-------------|
| 1 | Virtusa-Python-Expense-Tracker | Python | CLI expense tracker with CSV storage and pie chart |
| 2 | Virtusa-SQL-Retail-Analysis | SQL (MySQL/PostgreSQL) | Retail sales database with analytical queries |
| 3 | Virtusa-Java-Library-System | Java | Console-based library management system with OOP |

---

## Folder Structure

```
Virtusa-Assignment-Projects/
|
|-- Virtusa-Python-Expense-Tracker/
|   |-- main.py
|   |-- expenses.csv
|   `-- README.md
|
|-- Virtusa-SQL-Retail-Analysis/
|   |-- schema.sql
|   |-- data.sql
|   |-- queries.sql
|   `-- README.md
|
|-- Virtusa-Java-Library-System/
|   |-- Main.java
|   |-- Book.java
|   |-- User.java
|   |-- Library.java
|   `-- README.md
|
`-- README.md
```

---

## Quick Start

### Project 1 - Python Expense Tracker
```bash
cd Virtusa-Python-Expense-Tracker
pip install matplotlib
python main.py
```

### Project 2 - SQL Retail Analysis
```bash
mysql -u root -p
CREATE DATABASE retail_db;
USE retail_db;
SOURCE schema.sql;
SOURCE data.sql;
SOURCE queries.sql;
```

### Project 3 - Java Library System
```bash
cd Virtusa-Java-Library-System
javac Book.java User.java Library.java Main.java
java Main
```

---

## Technologies Used

- Python 3.x — csv, collections, datetime, matplotlib
- SQL — DDL, DML, JOINs, Aggregates, Window Functions
- Java 8+ — OOP, ArrayList, LocalDate, Scanner