# SmartSchool Liberia — Version 1

A starter multi-school school management system with React frontend, Spring Boot backend, MySQL database, JWT authentication, role-aware users, students, classes, subjects, grade entry and results.

## Requirements
- Java 17+
- Maven 3.9+
- MySQL 8+
- Node.js 20+
- VS Code or IntelliJ IDEA

## 1. Database
Create the database in MySQL Workbench:

```sql
CREATE DATABASE smartschool_liberia CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

Then edit `backend/src/main/resources/application.properties` and replace `YOUR_MYSQL_PASSWORD`.

## 2. Backend

```bash
cd backend
mvn spring-boot:run
```

Backend: http://localhost:8080

The first run creates a demo school and users:
- System admin: `admin` / `Admin@12345`
- School admin: `schooladmin` / `School@12345`

Change these credentials before production.

## 3. Frontend

Open a second terminal:

```bash
cd frontend
npm install
npm run dev
```

Open the Vite URL, normally http://localhost:5173.

## 4. Current modules
- Login/JWT
- Multi-school school records
- System admin school creation endpoint
- School-scoped students
- School-scoped classes
- School-scoped subjects
- Grade entry and automatic total/letter grade calculation
- Grade submission/approval endpoints
- Student result lookup

## 5. Next production modules
- Teachers and teacher assignments
- Parents and parent-child links
- Academic years and terms tables
- Enrollment/promotion/transfer
- Attendance
- Fees and payments
- PDF report cards
- Excel import/export
- Notifications
- Audit logs
- Password reset
- Stronger permission policies
- Database migrations
- Production deployment with HTTPS

## Important
The demo is a development foundation, not a production deployment. Replace the JWT secret, demo passwords, CORS origin and database credentials before deployment. Add database migrations, audit logging, backups, HTTPS and comprehensive authorization tests before real schools use it.
