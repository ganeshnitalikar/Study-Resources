CREATE TABLE user(
    uid INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(20),
    age INT
);

INSERT INTO user(name,age) VALUES('anil',35);
INSERT INTO user(name,age) VALUES('mukesh',40);
INSERT INTO user(name,age) VALUES('ramesh',45);
INSERT INTO user(name,age) VALUES('suresh',50);
INSERT INTO user(name,age) VALUES('ram',55);

CREATE TABLE product(
    pid INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(20),
    price DECIMAL(7,2)
);

INSERT INTO product(name,price) VALUES('Pen',20);
INSERT INTO product(name,price) VALUES('Pencil',10);
INSERT INTO product(name,price) VALUES('Book',50);
INSERT INTO product(name,price) VALUES('Eraser',5);