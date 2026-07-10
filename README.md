# Project Management System

A desktop-based **Project Management System** developed using **Java Swing** following **Object-Oriented Software System (OOSS)** principles. The application provides an intuitive interface to manage employees, clients, projects, assignments, billing, feedback, and issue tracking.

---

## Features

### Employee Management
- Add new employees
- Update employee details
- Delete employees
- View employee records in a table
- Store department, designation, skills, email, and phone number

### Client Management
- Add client information
- Update and delete clients
- Track project requests
- Manage project status
- View client details

### Project Management
- Create and manage projects
- Track project progress using a progress slider
- Maintain:
  - Project ID
  - Project Name
  - Client
  - Project Manager
  - Priority
  - Status
  - Budget
  - Completion Percentage
- Supports different project types using inheritance:
  - Development Project
  - Research Project
  - Maintenance Project

### Assignment Management
- Assign employees to projects
- Update assignments
- Delete assignments
- View assignment history

### Billing Management
- Generate invoices
- Track payment status
- Update billing information
- Delete bills
- Display billing records

### Feedback Management
- Collect client feedback
- Project stage-wise feedback
- Rating system
- View previous feedback

### Issue Tracker
- Log project issues
- Assign issues to employees
- Set issue severity
- Track issue status
- Update and delete issues

---

# Object-Oriented Concepts Used

This project demonstrates various OOP concepts:

- Encapsulation
- Inheritance
- Polymorphism
- Abstraction
- Composition
- GUI Programming using Java Swing

---

# Project Structure

```
ProjectManagementSystem
│
├── model
│   ├── Employee.java
│   ├── Client.java
│   ├── Project.java
│   ├── DevelopmentProject.java
│   ├── ResearchProject.java
│   ├── MaintenanceProject.java
│   ├── Assignment.java
│   ├── Billing.java
│   ├── Feedback.java
│   └── Issue.java
│
├── ui
│   ├── LoginFrame.java
│   ├── DashboardFrame.java
│   ├── EmployeeFrame.java
│   ├── ClientFrame.java
│   ├── ProjectFrame.java
│   ├── AssignmentFrame.java
│   ├── BillingFrame.java
│   ├── FeedbackFrame.java
│   └── IssueFrame.java
│
└── Main.java
```

---
# Technologies Used

- Java 21
- Java Swing
- AWT
- Object-Oriented Programming
- IntelliJ IDEA / VS Code / Eclipse

---

# Screens Included

- Login Screen
- Dashboard
- Employee Management
- Client Management
- Project Dashboard
- Assignment Tracker
- Billing System
- Feedback Management
- Issue Tracker

---

# Running the Project

### Clone the repository

```bash
git clone https://github.com/yourusername/ProjectManagementSystem.git
```

### Open the project

Open the project in:

- IntelliJ IDEA
- Eclipse
- VS Code

### Compile

```bash
javac Main.java
```

### Run

```bash
java Main
```

or execute the generated executable

---

## Login Credentials

Since this project does not use a database, a default administrator account has been provided for demonstration purposes.

| Username | Password |
|----------|----------|
| **admin** | **admin** |

Use the above credentials to log in to the Project Management System.

# Screenshots

You can place screenshots inside a folder named:

```
screenshots/
```

Example:

```
screenshots/
    login.png
    dashboard.png
    employee.png
    project.png
    billing.png
    issue.png
```


# UML Diagram

<img width="1652" height="1151" alt="OOSS_uml" src="https://github.com/user-attachments/assets/6f02f1bd-4e78-4b1f-83d7-708e9fda889e" />



---


