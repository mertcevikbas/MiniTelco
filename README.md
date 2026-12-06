# MiniTelco

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)

## Overview

MiniTelco is a telecommunications management application 
developed during my software engineering internship at Etiya.

The project focuses on customer, subscription, and service 
plan management using Java, Spring Boot, and MySQL.

## Features

- Customer management
- Telecommunications plan management
- Subscription management
- Database integration with MySQL
- Spring Data JPA repositories
- Environment-based database credentials

## Technologies

| Technology | Purpose |
| --- | --- |
| Java | Backend development |
| Spring Boot | Application framework |
| Spring Data JPA | Database operations |
| Hibernate | Object-relational mapping |
| MySQL | Relational database |
| Maven | Build and dependency management |

## Project Architecture

The application is organized into the following components:

- **Controllers:** Handle incoming requests.
- **Models:** Represent customers, plans, and subscriptions.
- **Repositories:** Manage database operations.
- **Resources:** Store application configuration.

## Security Practices

- Database credentials are provided through environment variables.
- Sensitive local configuration files are excluded using .gitignore.
- Generated build files are excluded from version control.

## Getting Started

### Prerequisites

- Java Development Kit (JDK)
- MySQL Server
- Git

### Clone the Repository

```bash
git clone https://github.com/mertcevikbas/MiniTelco.git
cd MiniTelco
```

### Database Configuration

Create a MySQL database:

```sql
CREATE DATABASE minitelco;
```

Configure the following environment variables:

```text
DB_USERNAME=your_database_username
DB_PASSWORD=your_database_password
```

### Run the Application

Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

Linux / macOS:

```bash
./mvnw spring-boot:run
```

## Learning Outcomes

Through this project, I gained practical experience in:

- Backend software development
- Java and Spring Boot
- Relational database management
- Object-oriented programming
- Repository-based architecture
- Secure configuration management

## Author

**Mert Çevikbaş**

Computer Engineering Student at Çankaya University

Developed during my software engineering internship at Etiya.
