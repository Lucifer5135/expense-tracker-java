# Expense Tracker – Java Console Application

## 📌 Overview
The **Expense Tracker** is a Java-based console application that helps users record, manage, and analyse their daily expenses.  
It allows users to store expenses with details such as amount, date, category, payment method, and description.  
The application also generates **monthly summaries**, **category-wise reports**, and allows deleting entries with an ID.

This project is created under **VITyarthi – Build Your Own Project** guidelines and demonstrates:
- Core Java concepts  
- OOP (Classes, Enums, Interfaces)  
- File handling  
- Collections Framework  
- Modular programming  

---

## 🚀 Features

### ✔ Core Functions
- Add new expense  
- View all expenses  
- View monthly expense summary  
- View category-wise summary  
- View highest expense in a selected month  
- Delete an expense by ID  

### ✔ Technical Features
- Data persistence using CSV file  
- Java Collections (List, Map)  
- Error handling (for date, amounts, invalid inputs)  
- Uses LocalDate and YearMonth from Java Time API  

---

## 🧱 Project Structure

```
src/
 ├─ Main.java
 ├─ ExpenseTrackerApp.java
 ├─ Expense.java
 ├─ Category.java
 ├─ ExpenseRepository.java
 ├─ FileExpenseRepository.java
 ├─ ExpenseService.java
 └─ ReportService.java

data/
 └─ expenses.csv (auto-created on first run)

README.md
statement.md
```

---

## 🛠 Technologies Used
- Java 8+  
- Java Collections Framework  
- Java Time API  
- File I/O (BufferedReader, BufferedWriter)  
- Object-Oriented Programming  

---

## ▶ How to Run

### **1. Compile the program**
Open terminal inside the `src` folder and run:

```bash
javac *.java
```

### **2. Run the program**

```bash
java Main
```

The menu will appear:

```
==== Expense Tracker ====
1. Add Expense
2. View All Expenses
3. View Monthly Summary
4. View Category-wise Summary
5. View Highest Expense in a Month
6. Delete Expense by ID
0. Exit
```

---

## 📊 Testing Instructions

- Add 5+ expenses with different categories  
- Delete an expense, check if removed  
- Check monthly totals by entering valid (YYYY-MM)  
- Check category-wise totals  
- Restart application → verify stored expenses reloaded from file  

---

## 🔮 Future Enhancements
- Add JavaFX GUI  
- Add charts and graphs  
- Add user authentication  
- Export report to PDF/CSV  
- Switch from file storage to database (MySQL/SQLite)  

---

## 👤 Author
Vyom Garg  
Java Project – Expense Tracker
