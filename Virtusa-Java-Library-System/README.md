# Library Management System

A console-based Library Management System built in Java using core OOP principles. Supports adding books, issuing to users, returning books, and calculating fines for late returns.

---

## Features

- Add new books to the library
- View all books with their availability status
- Issue a book to a registered user
- Return a book with automatic fine calculation (Rs 2 per day after 14 days)
- View all registered users
- Pre-loaded with sample books and users on startup
- Basic input validation on all fields

---

## Project Structure

```
Virtusa-Java-Library-System/
├── Main.java
├── Book.java
├── User.java
├── Library.java
└── README.md
```

---

## OOP Concepts Used

| Concept | Where Used |
|---------|-----------|
| Classes and Objects | Book, User, Library are separate classes |
| Encapsulation | All fields are private with getters and setters |
| Abstraction | Library hides internal list logic from Main |
| Separation of Concerns | UI in Main.java, logic in Library.java, data in model classes |

---

## How to Compile and Run

Make sure Java JDK 8 or above is installed:
```bash
java -version
```

Compile all files:
```bash
javac Book.java User.java Library.java Main.java
```

Run the program:
```bash
java Main
```

---

## Sample Output

```
==============================
  Library Management System
==============================

================================
         MAIN MENU
================================
  1. Add Book
  2. View All Books
  3. Issue Book
  4. Return Book
  5. View All Users
  6. Exit
================================
Enter choice: 2

--- All Books ---
  ID     | Title                               | Author               | Genre           | Status
  ----------------------------------------------------------------------------------------------------
  ID: 101   | The Alchemist                       | Paulo Coelho         | Fiction         | Available
  ID: 102   | Clean Code                          | Robert C. Martin     | Technology      | Available
  ID: 103   | Atomic Habits                       | James Clear          | Self-Help       | Available
  Total: 5 books
```

### Issuing a Book
```
Enter choice: 3
Enter Book ID to issue: 101
Enter User ID: U001
Book 'The Alchemist' issued to Aarav Sharma on 2024-04-15
Please return within 14 days to avoid a fine.
```

### Returning with Fine
```
Enter choice: 4
Enter Book ID to return: 101
Book 'The Alchemist' returned by Aarav Sharma.
Late return fine: Rs 6.00
```

---

## Fine Calculation Rule

- Free period: 14 days from issue date
- After 14 days: Rs 2 per extra day
- Example: Returned after 20 days means (20 - 14) x 2 = Rs 12 fine

---

## Pre-loaded Users

| User ID | Name | Email |
|---------|------|-------|
| U001 | Aarav Sharma | aarav@gmail.com |
| U002 | Priya Nair | priya@gmail.com |
| U003 | Rohan Mehta | rohan@gmail.com |
