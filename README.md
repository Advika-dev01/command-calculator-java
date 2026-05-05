# 🧮 Command-Line Calculator (Java)
## 📌 Description

This is a **command-based calculator** built using Java.
It allows users to perform mathematical operations by entering commands in a structured format.

Instead of using buttons, the calculator works like:
```
ADD 10 20
SUB 30 5
MUL 4 6
```
The program reads the input, processes the command, and prints the result.
---
## 🚀 Features

* ✅ Supports operations:

  * ADD (Addition)
  * SUB (Subtraction)
  * MUL (Multiplication)
  * MOD (Modulus)
  * POW (Power)
* ✅ Continuous input (runs until user types `EXIT`)
* ✅ Handles invalid inputs gracefully
* ✅ Simple and clean OOP-based design
---

## 🧠 Concepts Used
* Object-Oriented Programming (OOP)
* Classes and Methods
* Input Parsing (String → Data)
* Exception Handling
* Switch-case control structure
---
## 📂 Code Structure
```
Main Class
   ↓
CommandProcessor → Handles input & logic
   ↓
Calculator → Performs operations
```
## ▶️ How to Run

### Step 1: Compile

```
javac Main.java
```

### Step 2: Run

```
java Main
```
## 💻 Example Usage

enter command eg: 'ADD 10 20
enter EXIT to stop.....

ADD 10 20
Result 30

MUL 5 6
Result 30

ABC 10 5
Invalid command

10 A B
Invalid Input
```

## ⚠️ Error Handling

The program handles:

* ❌ Invalid command (e.g., XYZ)
* ❌ Wrong format (missing values)
* ❌ Non-numeric input

---

## 🎯 Learning Outcomes

* Understanding separation of responsibilities in Java
* Designing modular programs using OOP
* Handling user input and exceptions effectively

---

## 🔮 Future Improvements

* ➕ Add division operation
* 🖥 Convert to GUI-based calculator
* 🌐 Build REST API version (Spring Boot)
* 🧪 Add unit testing (JUnit)

