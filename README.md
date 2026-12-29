# OOP-PROJECT
# 🎓 CyberFaculty

**Faculty requests, records and research in one place.**

CyberFaculty is a Faculty Management System built in Java as an OOP semester project. Professors send requests, admins act on them, and each request carries an ID and status.

## ✨ Features

### 👨‍🏫 Professor
- View profile, timetable, salary, workload and deadlines
- Request leave or a deadline extension
- Submit complaints and salary issues
- Apply for a research grant
- Add, view and search publications

### 🛠️ Admin
- View professors and all requests
- Approve or reject requests
- Add and view deadlines
- Add, search and remove staff
- View pay statistics and preview raises

### 🖥️ Swing GUI
- Submit leave requests and complaints
- Add and search publications

## 🧠 OOP in Action

| Concept | Example |
|---|---|
| Inheritance | `Professor` and `Admin` extend `Person` |
| Abstraction | `FacultyRequest`, `Staff` |
| Polymorphism | `processRequest()`, `calculatePay()` |
| Interfaces | `Searchable`, `Reportable` |
| Generics | `Repository<T>` |
| Composition | `Professor` owns a `TimeTable` |

## 🛠️ Tech Stack
Java (JDK 25) · Swing · Maven · Serialization

## 🚀 Getting Started
1. Clone or download this repository.
2. Open it as a Maven project in NetBeans.
3. Select JDK 25, then **Clean and Build**.
4. Run `cyberfaculty.CyberFacultyApp`.

Choose **Exit** from the main menu to save your data.

## 🔮 Future Plans
- Secure login
- Database storage
- Multiple professors
- Automated tests
