# MyInventory

A Java-based desktop application for inventory management developed as a final project for a Software Development technical level course in 2024. This repository serves as a record of my academic progress and early experience with relational databases and GUI development.

## 🚀 Overview
**MyInventory** was designed to manage products, suppliers, and sales for small-scale retail operations. It features a Swing-based graphical user interface (GUI) and utilizes a MariaDB backend to handle persistence.

## 🛠️ Tech Stack
* **Language:** Java 11
* **Build Tool:** Maven
* **Database:** MariaDB / MySQL
* **ORM/Persistence:** Hibernate 6.1
* **GUI:** Java Swing

## 📋 Key Features
* **Authentication:** Login system for different employee privilege levels.
* **Database Schema:** Relational structure including Tables, Views, and Stored Procedures.
* **Automated Setup:** Uses `sql-maven-plugin` to automatically generate the database schema and seed initial data during the build process.
* **Architecture:** Organized into a package structure including DTO, Repository, Service, Persistence, and GUI.

## ⚙️ How to Run
1. **Prerequisites:** 
   * JDK 11 or higher.
   * A local MariaDB/MySQL server.
2. **Database Configuration:** 
   * Update the credentials in the `pom.xml` file under the `sql-maven-plugin` configuration.
3. **Build & Init:**
   ```bash
   mvn process-resources
   ```
   * This command executes the SQL scripts in src/main/resources to create the database and procedures.
4. **Execution:**
   ```bash
   mvn exec:java
   ```

## ⚠️ Academic Disclaimer
This project was a prototype created during my technical level course in 2024. While it contains architectural flaws, it is preserved here to demonstrate my learning journey and foundational skills in Java development.
