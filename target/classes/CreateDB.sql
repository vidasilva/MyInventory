CREATE DATABASE IF NOT EXISTS MyInventory;

USE MyInventory;

SET FOREIGN_KEY_CHECKS = 0;

CREATE OR REPLACE TABLE Employees (
  id BIGINT UNIQUE AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(25) DEFAULT 'N/A',
  email VARCHAR(25) DEFAULT 'N/A',
  job VARCHAR(25) DEFAULT 'N/A',
  salary DECIMAL(10,2) DEFAULT 0.00,
  hire_date DATE
);

CREATE OR REPLACE TABLE Users (
	id BIGINT UNIQUE AUTO_INCREMENT PRIMARY KEY,
    employee_id BIGINT,
    username VARCHAR(15),
    password TEXT,
    privilege CHAR,
    FOREIGN KEY(employee_id) REFERENCES Employees(id)
);

CREATE OR REPLACE TABLE Suppliers(
	id BIGINT UNIQUE AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(25) DEFAULT 'N/A',
    email VARCHAR(25) DEFAULT 'N/A'
);

CREATE OR REPLACE TABLE Products (
  id BIGINT UNIQUE PRIMARY KEY AUTO_INCREMENT,
  name VARCHAR(255) DEFAULT 'N/A',
  description TEXT,
  reorder_level INT DEFAULT 0,
  supplier_id BIGINT REFERENCES Suppliers(id)
);

CREATE OR REPLACE TABLE Price (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  product_id BIGINT REFERENCES Products(id),
  price_type ENUM('SALE', 'SUPPLY') NOT NULL, 
  price DECIMAL(10,2) NOT NULL
);

CREATE OR REPLACE TABLE Inventory(
	id BIGINT UNIQUE AUTO_INCREMENT PRIMARY KEY,
    product_id BIGINT,
    stocklevel INT DEFAULT 0,
    FOREIGN KEY(product_id) REFERENCES Products(id)
);


CREATE OR REPLACE TABLE ProductSuppliers (
  product_id BIGINT REFERENCES Products(id),
  supplier_id BIGINT REFERENCES Suppliers(id),
  PRIMARY KEY (product_id, supplier_id) -- Composite primary key
);

CREATE OR REPLACE TABLE Sales(
	id BIGINT UNIQUE AUTO_INCREMENT PRIMARY KEY,
    employee_id BIGINT,
    date DATE,
    total DECIMAL(10,2) DEFAULT 0.00,
    details TEXT
);

CREATE OR REPLACE TABLE Cart_Items(
	id BIGINT AUTO_INCREMENT PRIMARY KEY,
    quantity INT DEFAULT 0,
    product_id BIGINT REFERENCES Products(id),
    sale_id BIGINT REFERENCES Sales(id)
);

CREATE OR REPLACE TABLE Orders (
    id BIGINT UNIQUE AUTO_INCREMENT PRIMARY KEY,
    date DATE,
    employee_id BIGINT,
    details VARCHAR(255) DEFAULT 'N/A',
    total DECIMAL(10,2) DEFAULT 0.00,
    status VARCHAR(50) DEFAULT 'N/A'
);

CREATE OR REPLACE TABLE Order_Items (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    order_id BIGINT,
    product_id BIGINT,
    quantity INT DEFAULT 0,
    FOREIGN KEY (order_id) REFERENCES Orders(id),
    FOREIGN KEY (product_id) REFERENCES Products(id)
);

CREATE OR REPLACE TABLE Reports (
  id BIGINT UNIQUE AUTO_INCREMENT PRIMARY KEY,
  date DATE NOT NULL,
  income DECIMAL(10,2) DEFAULT 0.00,
  expenses DECIMAL(10,2) DEFAULT 0.00,
  details VARCHAR(255) DEFAULT 'N/A'
);

CREATE OR REPLACE TABLE Transactions (
    id BIGINT UNIQUE AUTO_INCREMENT PRIMARY KEY,
    date DATE NOT NULL,
	amount DECIMAL(10,2) DEFAULT 0.00,
	type ENUM('INCOME', 'EXPENSE') NOT NULL,
    employee_id BIGINT,
    report_id BIGINT,
    FOREIGN KEY (employee_id) REFERENCES Employees(id),
    FOREIGN KEY (report_id) REFERENCES Reports(id)
);

CREATE OR REPLACE TABLE Reports_Transactions(
	report_id BIGINT REFERENCES Reports(id),
    transaction_id BIGINT REFERENCES Transactions(id)
);

CREATE OR REPLACE TABLE Balance (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    amount DECIMAL(10,2) DEFAULT 0.00
);

SET FOREIGN_KEY_CHECKS = 1;
