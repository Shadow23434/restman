<h1 align="center">RestMan</h1>

<p align="center">
  <strong>Restaurant Management Web Application</strong>
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-21-orange" alt="Java 21" />
  <img src="https://img.shields.io/badge/Servlet-4.0-blue" alt="Servlet 4.0" />
  <img src="https://img.shields.io/badge/Maven-WAR-red" alt="Maven WAR" />
  <img src="https://img.shields.io/badge/Database-MySQL-blue" alt="MySQL" />
</p>

> A Java Servlet/JSP web application for restaurant customer browsing, authentication, invoice management, and dish revenue reporting.

---

## Table of Contents
[](#table-of-contents)

- [About The Project](#about-the-project)
- [The Goals of This Project](#the-goals-of-this-project)
- [Features](#features)
- [Technologies - Libraries](#technologies---libraries)
- [Project Structure](#project-structure)
- [How to Run](#how-to-run)
- [Application Routes](#application-routes)
- [Build](#build)
- [License](#license)

## About The Project
[](#about-the-project)

**RestMan** is a restaurant management web application built with Java Servlet, JSP, Maven, and MySQL. The project follows a simple MVC structure with Servlet controllers, JSP views, model classes, and DAO-based database access.

The application supports customer-facing pages for browsing dishes and manager-facing pages for viewing invoices and dish revenue reports.

## The Goals of This Project
[](#the-goals-of-this-project)

- Build a Java web application using Servlet/JSP without a high-level framework.
- Apply MVC architecture to separate controller, view, model, and data access responsibilities.
- Implement authentication and protected manager routes.
- Connect to MySQL using JDBC with HikariCP connection pooling.
- Provide basic restaurant management features such as dish search, invoice viewing, and revenue reporting.

## Features
[](#features)

| Feature | Status |
| --- | --- |
| Customer home page | Completed |
| Dish search | Completed |
| Dish detail page | Completed |
| User registration | Completed |
| User login/logout | Completed |
| Authentication filter for manager pages | Completed |
| Manager dashboard | Completed |
| Invoice report | Completed |
| Dish revenue report | Completed |
| Dish revenue detail report | Completed |

## Technologies - Libraries
[](#technologies---libraries)

- **Java 21** — main programming language.
- **Java Servlet 4.0** — request handling and controller layer.
- **JSP/JSTL** — server-side view rendering.
- **Maven** — dependency management and WAR packaging.
- **MySQL** — relational database.
- **JDBC** — database access.
- **HikariCP** — database connection pooling.
- **jBCrypt** — password hashing.
- **Gson** — JSON processing.
- **HTML/CSS** — user interface styling.

## Project Structure
[](#project-structure)

```bash
restman/
├── pom.xml
├── src/main/java/com/restman/
│   ├── controller/        # Servlet controllers and filters
│   ├── dao/               # Data access objects
│   ├── db/                # Database connection configuration
│   └── model/             # Domain models
└── src/main/webapp/
    ├── WEB-INF/views/     # JSP pages
    ├── static/css/        # Stylesheets
    └── index.jsp
```

## How to Run
[](#how-to-run)

### Prerequisites
[](#prerequisites)

- Java 21+
- Maven
- MySQL
- Apache Tomcat or another Servlet 4.0 compatible container

### Database Configuration
[](#database-configuration)

Create a `db.properties` file in `src/main/resources` with your MySQL connection information:

```properties
driverClass=com.mysql.cj.jdbc.Driver
jdbcUrl=jdbc:mysql://localhost:3306/restman
username=root
password=your_password
maximumPoolSize=10
```

### Build
[](#build)

```bash
mvn clean package
```

The WAR file will be generated at:

```bash
target/restman.war
```

### Run with Tomcat
[](#run-with-tomcat)

Copy the generated WAR file to the Tomcat `webapps` directory:

```bash
cp target/restman.war $CATALINA_HOME/webapps/
```

Then start Tomcat and open:

```bash
http://localhost:8080/restman
```

## Application Routes
[](#application-routes)

| Route | Description |
| --- | --- |
| `/` | Welcome page |
| `/customer-home` | Customer home page |
| `/search` | Search dishes |
| `/dish-detail` | View dish detail |
| `/register` | User registration |
| `/login` | User login |
| `/logout` | User logout |
| `/manager-home` | Manager dashboard |
| `/report/invoice` | Invoice report |
| `/report/dish` | Dish revenue report |
| `/report/dish/detail` | Dish revenue detail |

## Build
[](#build)

```bash
mvn clean package
```

## License
[](#license)

This project is for educational purposes.