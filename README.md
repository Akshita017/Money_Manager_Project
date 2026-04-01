# 💰 Money Manager Web Application

A full-stack Expense Tracking Web App that helps users efficiently manage their daily finances by tracking income and expenses.

---

## 🚀 Project Overview

The **Money Manager Project** is designed to simplify personal finance management. Users can add, view, and filter transactions, helping them understand their spending habits and make better financial decisions.

---

## ✨ Features

* ➕ Add Income & Expenses
* 📋 View All Transactions
* 📂 Categorize Expenses
* 🔍 Filter by Category
* 📊 Track Spending Behavior
* ⚡ Fast and Responsive UI
* 🔐 Secure Backend with Spring Boot

---

## 🛠️ Tech Stack

### Frontend

* React.js
* HTML5
* CSS3

### Backend

* Java (Spring Boot)

### Database

* MySQL

---

## 📁 Folder Structure

```
Money_Manager_Project/
│
├── moneymanager/          # Spring Boot Backend
├── moneymanagerwebapp/    # React Frontend
└── README.md
```

---

## ⚙️ Setup Instructions

### 1️⃣ Clone the Repository

```bash
git clone https://github.com/Akshita017/Money_Manager_Project.git
cd Money_Manager_Project
```

---

### 2️⃣ Backend Setup (Spring Boot)

* Navigate to backend folder:

```bash
cd moneymanager
```

* Open project in IntelliJ / Eclipse
* Configure database in `application.properties`:

```
spring.datasource.url=jdbc:mysql://localhost:3306/moneymanager
spring.datasource.username=your_username
spring.datasource.password=your_password
spring.jpa.hibernate.ddl-auto=update
```

* Run the application

---

### 3️⃣ Frontend Setup (React)

```bash
cd moneymanagerwebapp
npm install
npm start
```

---

## 🗄️ Database Setup

* Install MySQL
* Create database:

```sql
CREATE DATABASE moneymanager;
```

---

## 🧠 Future Enhancements

* 📊 Charts & Graphs for analytics
* ☁️ Cloud deployment (AWS / Render)
* 🔔 Alerts & Notifications
* 👥 Multi-user authentication
* 📱 Fully responsive design

---

## 🔐 Best Practices

* Do not upload sensitive data (like database credentials)
* Use environment variables for secure configuration

---

## 👩‍💻 Author

**Akshita Maheshwari**

* GitHub: https://github.com/Akshita017

---

## ⭐ Support

If you like this project, please give it a ⭐ on GitHub!
