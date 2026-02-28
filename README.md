# TaskForge 

TaskForge is a Task Management Web Application built using Spring Boot.
It allows users to securely login and manage their tasks efficiently.

# Tech Stack

- Java 17
- Spring Boot
- Spring MVC
- Spring Security
- Spring Data JPA
- H2 / MySQL
- Thymeleaf
- HTML & CSS

#Features

- Secure Login System
-  Add New Tasks
-  View All Tasks
-  Update Task Status
-  Delete Tasks
-  Due Date Management
-  Priority Selection (High / Medium / Low)
-  Dashboard View

  
# Architecture

This project follows MVC architecture:

- Controller → Handles HTTP requests
- Service → Business logic
- Repository → Database operations
- Entity → Database model
- View → Thymeleaf templates

---

# Database

Currently uses:
- H2 In-Memory Database (Development)

Can be easily configured to:
- MySQL


# Authentication

Implemented using Spring Security with:
- Username / Password validation
- Protected dashboard access
- Login redirection

# How To Run

1. Clone the repository:https://github.com/Pooja-chincholkar/taskforge.git
2. Open project in IntelliJ / Eclipse
3. Run: 
4. Open browser: http://localhost:8082

# Author
Pooja Chincholkar
