CREATE DATABASE turnos_db;

USE turnos_db;

CREATE TABLE turnos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    persona VARCHAR(100),
    hora_inicio INT,
    hora_fin INT
);