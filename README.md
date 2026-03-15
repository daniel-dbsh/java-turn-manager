# Java Turn Manager

Console application to manage work shifts using **Java and MySQL (JDBC)**.

This project demonstrates basic backend concepts such as database connection, DAO pattern and console interaction.

---

## Features

* Add work shifts
* Prevent overlapping shifts
* Check if a person is busy at a specific hour
* Delete shifts
* Store data in a MySQL database

---

## Technologies

* Java
* JDBC
* MySQL
* DAO Pattern
* Git

---

## Project Structure

```
src
├── Main.java
├── Turno.java
├── GestorTurnos.java
├── TurnoDAO.java
└── DatabaseConnection.java
```

---

## Database

The application uses a MySQL database called **turnos_db**.

Example schema:

```sql
CREATE DATABASE turnos_db;

USE turnos_db;

CREATE TABLE turnos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    persona VARCHAR(100),
    hora_inicio INT,
    hora_fin INT
);
```

---

## How to Run

1. Create the database using the provided `database.sql` file.
2. Configure your MySQL credentials in:

```
DatabaseConnection.java
```

3. Run the application from:

```
Main.java
```

---

## Author

Daniel Salazar
Aspiring backend developer focused on **Java and Spring Boot**.
