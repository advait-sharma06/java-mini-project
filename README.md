# java-mini-project
# 🔐 Password Strength Checker

## 📌 Problem Statement
In today’s digital world, weak passwords are one of the main causes of security breaches. Many users create simple and easily guessable passwords, making their accounts vulnerable.

This project aims to:
- Evaluate the strength of a password
- Provide feedback on its security level
- Suggest improvements for stronger passwords

---

## 🚀 Project Description
The **Password Strength Checker** is a Java console-based application that analyzes a user’s password and determines its strength based on multiple security rules.

### 🔍 Features:
- Accepts password input from the user
- Checks for:
  - Minimum length (≥ 8 characters)
  - Uppercase letters (A–Z)
  - Lowercase letters (a–z)
  - Digits (0–9)
  - Special characters (!@#$%^&*)
- Generates a **strength score (0 to 5)**
- Displays:
  - Strength label (Very Weak → Very Strong)
  - Visual strength bar
  - Condition-wise analysis (✔ / ✘)
- Provides suggestions to improve weak passwords
- Runs continuously until user types `exit`

---
## 🧠 Concepts Used

### 💡 Core Java Concepts:
- **Classes & Methods** – Modular design using multiple methods
- **String Handling** – `length()`, `toCharArray()`, `contains()`
- **Loops** – Iteration using `for-each`
- **Conditional Statements** – `if-else` for validations
- **Boolean Logic** – Methods return `true/false`
- **User Input** – `Scanner` class
- **Control Flow** – `while`, `break`, `continue`
- **Console Formatting** – Symbols and visual strength bar

---
