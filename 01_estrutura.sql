SHOW databases LIKE 'ebac_modulo38';

CREATE DATABASE ebac_modulo38
    CHARACTER SET utf8mb4;

USE ebac_modulo38;

CREATE TABLE usuarios (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    email VARCHAR(254) NOT NULL
) ENGINE = InnoDB;

DESCRIBE ebac_modulo38.usuarios;