# Mini-Store App (User Story 3)

## 📌 Project Overview
This project is the **third user story (US3)** of the Mini-Store application series.  
It is a **Java desktop application** that manages a product inventory using **JOptionPane** for the user interface, **interfaces** for decoupling business logic, and **JDBC** for database persistence.

The application allows users to perform **CRUD operations** on a relational database (`products` table), while applying clean architecture principles (Entity, Model, Service, Controller, UI).

---

## 🛠 Features
- Add new products (with name, price, and stock).
- List all products in the inventory.
- Update product price.
- Update product stock.
- Delete products by ID.
- Search products by name (using `LIKE`).
- Exit with a summary of performed operations (creates, updates, deletes).
- Validation of inputs (empty fields, numeric format, non-negative stock).
- Duplicate prevention (`UNIQUE name` constraint).
- Error handling with user-friendly messages.

---

## 📂 Project Structure
```
src/
 ├── Main.java                       # Entry point
 ├── ui/
 │    └── MainMenu.java              # Handles menu with JOptionPane
 ├── controller/
 │    └── ProductController.java     # Coordinates UI and service layer
 ├── model/
 │    ├── Repository.java            # Generic repository interface
 │    ├── ProductModel.java          # JDBC implementation of repository
 │    └── InventoryService.java      # Business logic for inventory
 ├── entity/
 │    └── Product.java               # Product entity (id, name, price, stock)
 ├── database/
 │    └── ConnectionFactory.java     # JDBC connection using db.properties
 ├── utils/
 │    ├── InputRequester.java        # Utility for input validation via JOptionPane
 │    └── JOptionPaneUtils.java      # Utility for showing messages
 └── db.properties                   # Database configuration
```

---

## ⚙️ Configuration
Database credentials are stored in `db.properties`:

```properties
url=jdbc:mysql://localhost:3306/Mini_store_app
user=root
password=your_password
driver=com.mysql.cj.jdbc.Driver
```

---

## 🚀 How to Run
1. Clone the repository
    ```properties
   git clone https://github.com/AndresN329/US3-Mini-Store-App.git
   cd US3-Mini-Store-App
   ```
2. Set up the database
- Create a MySQL database, for example:
    ```properties
   CREATE DATABASE Mini_store_app;
   USE mini_store;
   ```
- Create the products table:
   ```properties
  CREATE TABLE products (
   id INT PRIMARY KEY AUTO_INCREMENT,
   name VARCHAR(100) UNIQUE NOT NULL,
   price DECIMAL(10,2) NOT NULL,
   stock INT NOT NULL CHECK (stock >= 0));
  ```
3. Configure database connection
   Edit the file `src/db.properties` with your credentials:
    ```properties
   url=jdbc:mysql://localhost:3306/mini_store
   user=root
   password=your_password
   driver=com.mysql.cj.jdbc.Driver
   ```

4. Add JDBC Driver

- Download the MySQL Connector/J JAR from MySQL official site.
- Add it to your classpath or configure it in your IDE (IntelliJ/Eclipse).

5. Compile the project
    ```properties
    javac -cp "lib/mysql-connector-j-9.0.0.jar" -d out src/**/*.java
   ```

6. Run the application
    ```properties
    java -cp "out:lib/mysql-connector-j-9.0.0.jar" Main
   ```
---

## ✅ Acceptance Criteria
- Application compiles and runs without errors.
- All menu options are functional via **JOptionPane** only.
- CRUD operations work against the database using **JDBC with PreparedStatement**.
- Inputs are validated (no empty strings, numeric checks, stock ≥ 0).
- Duplicate names are handled with proper error messages.
- A final summary of operations is displayed upon exit.

---

## 📊 Story Points
**20** (estimated complexity and effort for US3).

---

👉 This project demonstrates **JDBC basics, clean architecture with interfaces, and user interaction with JOptionPane**.  
