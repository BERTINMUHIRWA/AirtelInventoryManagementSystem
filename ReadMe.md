# Airtel Inventory Management System

A secure, fast, and reliable web application built with **Spring Boot**, **Thymeleaf**, and **MySQL** to manage organizational assets, employees, assignments, and audit logs.  
This system provides role-based access control, authentication, and a professional dashboard for administrators and users.

---

## 🚀 Features

### Access the system

Open http://localhost:8080/login (localhost in Bing)

Login with:

- **Username:** 24RP05971
- **Password:** 23RP02457

### 🔐 Authentication & Security
- Custom login/logout system with Spring Security
- BCrypt password hashing for secure credential storage
- Role-based access (`ADMIN`, `USER`) with restricted views

### 📊 Dashboard
- Clean, professional dashboard with Bootstrap cards
- Quick navigation to assets, employees, assignments, and audit logs
- Displays logged-in user and role information

### 🖥️ Asset Management
- Add, edit, delete, and view assets
- Track asset availability and status
- Integrated audit logging for all asset actions

### 👥 Employee Management
- CRUD functionality for employees
- Assign roles and responsibilities
- Secure storage of employee data

### 📌 Assignment Management
- Assign assets to employees
- Track assignment history
- Prevent duplicate or invalid assignments with validation

### 📝 Audit Logs
- Automatic logging of all CRUD and assignment actions
- Viewable in a dedicated audit log page
- Ensures transparency and accountability

---

## 🛠️ Tech Stack
- **Backend:** Spring Boot (Java 17), Spring Security, Spring Data JPA
- **Frontend:** Thymeleaf, Bootstrap 5, FontAwesome
- **Database:** MySQL (via XAMPP or standalone)
- **Build Tool:** Maven

---

📸 Screenshots
# Login Page
![Dashboard](screenshots/login.png)

# Dashboard
![Dashboard](screenshots/dashboard.png)

# Assets Management
![Dashboard](screenshots/asset.png)

# Employees Management
![Dashboard](screenshots/employee.png)

# Audit Logs
![Dashboard](screenshots/audit.png)

👨‍💻 Contributors
Muhirwa Bertin & Mukundente Flavia – Developer & Designer