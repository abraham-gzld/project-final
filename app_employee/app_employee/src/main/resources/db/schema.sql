CREATE DATABASE IF NOT EXISTS session_db
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE session_db;

CREATE TABLE IF NOT EXISTS departament (
    departament_id INT NOT NULL AUTO_INCREMENT,
    `name` VARCHAR(255),
    PRIMARY KEY (departament_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE IF NOT EXISTS employee (
    employee_id INT NOT NULL AUTO_INCREMENT,
    `name` VARCHAR(255),
    email VARCHAR(255),
    `password` VARCHAR(255),
    phone VARCHAR(255),
    departament_id INT NULL,
    PRIMARY KEY (employee_id),
    CONSTRAINT fk_employee_departament
        FOREIGN KEY (departament_id) REFERENCES departament (departament_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE IF NOT EXISTS project (
    project_id INT NOT NULL AUTO_INCREMENT,
    project_name VARCHAR(255),
    departament_id INT NULL,
    PRIMARY KEY (project_id),
    CONSTRAINT fk_project_departament
        FOREIGN KEY (departament_id) REFERENCES departament (departament_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
