INSERT INTO Employees(name, email, job, salary, hire_date)
VALUES ('Testando da Silva', 'testando@email.com', 'Manager', 5647.63, '2024-05-23'),
       ('Testiano Almeida', 'test@email.com', 'Floor Staff', 2130.90, '2024-04-09');

INSERT INTO Users(employee_id, username, password, privilege)
VALUES (1, 'adm', MD5('123'), 'M'),
       (2, 'seila23', MD5('123'), 'O');

INSERT INTO Suppliers(name, email)
VALUES('Nome Criativo', 'nome@email.com'),
('Chinês da 25 de Março', 'email@email.com');

INSERT INTO Products(supplier_id, name, description, reorder_level)
VALUES(1, 'IPhone X', 'Iphone', 0),
(2, 'Vision Pro', 'Perfeito para se usar em público e afastar garotas!!', 0),
(2, 'Air Jordan IV', 'Totalmente original', 0);

INSERT INTO Price(product_id, price_type, price)
VALUES(1, 'SUPPLY', 3000.00),
(1, 'SALE', 6000.00),
(2, 'SUPPLY', 16000.00),
(2, 'SALE', 24000.00),
(3, 'SUPPLY', 250.00),
(3, 'SALE', 600.00);

INSERT INTO Inventory(product_id, stocklevel)
VALUES(1, 2), (2, 1), (3, 5);

INSERT INTO Balance(amount)
VALUE(0.0);
