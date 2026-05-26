# 📚 Library Management System

A console-based **Library Management System** built with **Java, JDBC, and MySQL** demonstrating Core Java fundamentals, Object-Oriented Programming, and database connectivity.

---

## 🚀 Features

- **Book Management** — Add, view, and delete books
- **Member Management** — Register and view library members
- **Issue & Return** — Issue books to members with date tracking, return books with availability update
- **Stock Control** — Automatically updates book quantity on issue/return
- **Input Validation** — Exception handling for invalid inputs and edge cases

---

## 🛠️ Tech Stack

| Layer | Technology |
|-------|-----------|
| Language | Java (Core Java, OOP) |
| Database | MySQL |
| Connectivity | JDBC (Java Database Connectivity) |
| Concepts | Inheritance, Encapsulation, Exception Handling, PreparedStatements |

---

## 📁 Project Structure

```
LibraryManagementSystem/
├── src/
│   ├── Main.java           # Entry point, menu-driven interface
│   ├── DBConnection.java   # JDBC connection handler
│   ├── Book.java           # Book model class (OOP)
│   ├── Member.java         # Member model class (OOP)
│   └── LibraryService.java # All CRUD operations
├── sql/
│   └── library_db.sql      # Database schema + sample data
└── README.md
```

---

## ⚙️ How to Run

### Prerequisites
- Java JDK 17+
- MySQL Server
- MySQL JDBC Driver (`mysql-connector-java`)

### Step 1 — Set up the Database
Open MySQL Workbench or terminal and run:
```bash
mysql -u root -p < sql/library_db.sql
```
Or open `sql/library_db.sql` in MySQL Workbench and execute it.

### Step 2 — Add JDBC Driver
Download `mysql-connector-java-8.x.xx.jar` from [MySQL Downloads](https://dev.mysql.com/downloads/connector/j/)
Place it in the project root folder.

### Step 3 — Update DB Credentials
In `src/DBConnection.java`, update:
```java
private static final String PASSWORD = "your_mysql_password";
```

### Step 4 — Compile & Run
```bash
# Compile
javac -cp mysql-connector-java-8.x.xx.jar src/*.java -d out/

# Run
java -cp out:mysql-connector-java-8.x.xx.jar Main
```
> On Windows, replace `:` with `;` in the classpath

---

## 💡 Key Java Concepts Demonstrated

- **OOP** — Separate classes for `Book`, `Member`, `LibraryService` with encapsulation
- **JDBC** — `Connection`, `PreparedStatement`, `ResultSet` for database operations
- **Exception Handling** — `try-with-resources`, `SQLException` handling throughout
- **Collections** — `ArrayList` for in-memory data handling
- **Java I/O** — `Scanner` for user input with validation

---

## 📸 Sample Output

```
  ╔══════════════════════════════════════╗
  ║    LIBRARY MANAGEMENT SYSTEM         ║
  ║    Built with Java + JDBC + MySQL    ║
  ╚══════════════════════════════════════╝

  ┌──────────────────────────────┐
  │         MAIN MENU            │
  ├──────────────────────────────┤
  │  1. Manage Books             │
  │  2. Manage Members           │
  │  3. Issue / Return Books     │
  │  4. Exit                     │
  └──────────────────────────────┘
```

---

## 👩‍💻 Author

**Sudipti Anurag** — B.Tech CSE, 3rd Year  
[LinkedIn](https://linkedin.com/in/sudiptianurag-05267b281) | [GitHub](https://github.com/sudiptianurag)
# Library-Management-System
