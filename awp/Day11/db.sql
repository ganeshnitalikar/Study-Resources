DROP TABLE IF EXISTS courses;

CREATE TABLE courses(
    cid INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(20),
    description TEXT,
    fees DECIMAL(9,2),
    image VARCHAR(100)
);