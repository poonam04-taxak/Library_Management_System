# 📚 Library Management System (OOP in Java)

## 🧩 Project Overview
The **Library Management System** is a simple console-based Java application developed using **Object-Oriented Programming (OOP)** principles.  
It allows users to **add books**, **issue books**, and **return books** efficiently while understanding key OOP concepts like **Abstraction, Encapsulation, Inheritance, and Polymorphism**.

---

## 🧠 Key Concepts Used
- **Abstraction** – Hiding implementation details and showing only necessary functionalities.  
- **Encapsulation** – Keeping book and user data secure using private fields and public getters/setters.  
- **Inheritance** – Common properties reused across classes.  
- **Polymorphism** – Method overriding to customize behavior.  
- **Constructor Chaining** – Reusing constructor logic using `this()` and `super()`.  

---

## 🏗️ Classes Used
1. **Book.java**
   - Attributes: `id`, `title`, `author`, `isIssued`
   - Methods: `issueBook()`, `returnBook()`, `displayBookDetails()`

2. **User.java**
   - Attributes: `userId`, `userName`, `issuedBook`
   - Methods: `issueBook(Book)`, `returnBook()`

3. **Library.java**
   - Attributes: `ArrayList<Book> books`, `ArrayList<User> users`
   - Methods: `addBook()`, `addUser()`, `issueBook()`, `returnBook()`, `showAvailableBooks()`

4. **Main.java**
   - Contains `main()` method with menu-driven logic to test all features.

---

## ⚙️ Features
✅ Add new books to the library  
✅ Add users  
✅ Issue a book to a user  
✅ Return a book  
✅ View all available books  

---

## 🧰 Tools & Technologies
- **Language:** Java  
- **IDE:** VS Code  
- **Version Control:** Git, GitHub  
- **Execution:** Terminal  

---

## 📸 Output Example
Welcome to Library Management System

Add Book
Add User
Issue Book
Return Book
View Books
Exit

---

## 🚀 How to Run
1. Clone this repository  
   ```bash
   git clone https://github.com/poonam04-taxak/Library_Management_System.git
Open in VS Code

Compile and run:
javac *.java
java Main

🧾 Interview Questions Covered

1.What is abstraction?
2.Difference between interface and abstract class?
3.Explain polymorphism with example.
4.What is method overriding?
5.Explain “IS-A” vs “HAS-A” relationships.
6.Why use inheritance?
7.What is dynamic binding?
8.What is constructor chaining?
9.How to implement encapsulation?
10.Explain super keyword.

👩‍💻 Author
Poonam Taxak
📧 poonamtaxak04@gmail.com
🔗 GitHub | LinkedIn
