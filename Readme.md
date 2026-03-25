# 📚 Library Management System

A beginner‑friendly Java project that demonstrates **object‑oriented programming**, **collections**, and **file handling**.  
It allows users to manage books and members, borrow/return books, and save/load data using serialization.

---

## 🚀 Features
- Add, view, and manage **Books** and **Members**
- Data persistence using serialization (books and members saved across runs)
- Borrow and return books with validation
- Save and load data using `FileHandler`
- Demonstrates use of **generics**, **interfaces**, and `@Override`
- Reset option to clear all saved data and start fresh

---

## 🛠️ Technologies Used
- Java (OOP, Generics, Serialization)
- Collections Framework (`List`, `ArrayList`)
- File I/O (`ObjectOutputStream`, `ObjectInputStream`)

---

## Project Structure
src/
 └── com/library
      ├── model
      │    ├── Book.java
      │    └── Member.java
      ├── service
      │    └── LibraryService.java
      ├── util
      │    └── FileHandler.java
      └── Main.java

---

### Resetting the Library
Choose the "Reset" option from the menu to clear all saved books, members, and borrowed records. 
This overwrites the data files (`books.dat`, `members.dat`) with empty lists, so the system restarts clean.

---
## 🎯 Learning Highlights
- Difference between **class, object, interface, package**
- How to use **`@Override`** for `toString()` and interface methods
- Why modern Java prefers **`Optional<T>`** over `null`
- How to organize code with **packages** and a professional README

---

## 👩‍💻 Author
**Roopa** — Early‑career developer focused on Java.  
Passionate about building clean, resume‑worthy projects and learning modern best practices.
