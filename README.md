# Student REST API using JDBC

A simple Java REST API project built using JDBC, MySQL, and Jersey framework.
This project performs CRUD operations on student records stored in a MySQL database.

## Features

* Get all students
* Get student by ID
* Add student
* Update student
* Delete student
* JSON and XML response support

## Technologies Used

* Java
* JDBC
* MySQL
* Jersey REST API
* Apache Tomcat
* Maven

## API Endpoints

| Method | Endpoint                          | Description       |
| ------ | --------------------------------- | ----------------- |
| GET    | `/vbitstudent`                    | Get all students  |
| GET    | `/vbitstudent/{id}`               | Get student by ID |
| POST   | `/vbitstudent/addstudent`         | Add student       |
| PUT    | `/vbitstudent/updatestudent`      | Update student    |
| DELETE | `/vbitstudent/deletestudent/{id}` | Delete student    |

## Database

Database Name: `rest`

Table Structure:

```sql
CREATE TABLE students (
    id INT PRIMARY KEY,
    name VARCHAR(100),
    points INT
);
```

## How to Run

1. Clone the repository
2. Configure MySQL username and password
3. Run the project on Tomcat server
4. Test APIs using Postman

## Learning Outcome

This project helped me understand:

* JDBC connectivity
* REST API development
* CRUD operations
* PreparedStatement usage
* MySQL integration
* HTTP methods in REST
