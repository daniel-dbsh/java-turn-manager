\# Java Turn Manager



Console application to manage work shifts using \*\*Java and MySQL (JDBC)\*\*.



This project demonstrates basic backend concepts such as database connection, DAO pattern and console interaction.



\## Features



\* Add work shifts

\* Prevent overlapping shifts

\* Check if a person is busy at a specific hour

\* Delete shifts

\* Store data in MySQL database



\## Technologies



\* Java

\* JDBC

\* MySQL

\* DAO Pattern



\## Project Structure



```

src

├── Main.java

├── Turno.java

├── GestorTurnos.java

├── TurnoDAO.java

└── DatabaseConnection.java

```



\## Database



The application uses a MySQL database called \*\*turnos\_db\*\*.



Example schema:



```sql

CREATE DATABASE turnos\_db;



USE turnos\_db;



CREATE TABLE turnos (

&#x20;   id INT AUTO\_INCREMENT PRIMARY KEY,

&#x20;   persona VARCHAR(100),

&#x20;   hora\_inicio INT,

&#x20;   hora\_fin INT

);

```



\## Author



Daniel Salazar

Aspiring backend developer focused on \*\*Java and Spring Boot\*\*.



