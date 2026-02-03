# 🏦 Bank Interest Calculator (Java)

## 📌 Overview

The **Bank Interest Calculator** is a beginner-friendly Java application that demonstrates the concept of **inheritance and method overriding** using a real-world banking scenario. It calculates interest for different types of bank accounts by applying customized interest rates defined in child classes.

This project is well-suited for **students, Java beginners, and interview preparation**, as it shows how a base class can define common structure while subclasses provide specific implementations.

---

## 🎯 Problem Statement

Create a base class `BankAccount` with a method `calculateInterest()`. Implement two subclasses:

* **SavingsAccount** → Interest rate: **5%**
* **CurrentAccount** → Interest rate: **3%**

The program calculates and displays interest based on the account type.

---

## 🏗️ Project Structure

```
BankInterestCalculationApp.java
│
├── BankAccount        (Base Class)
├── SavingsAccount     (Child Class)
└── CurrentAccount     (Child Class)
```

---

## 🧩 Class Explanation

### 🔹 BankAccount (Base Class)

* Field:

  * `savings` – Account balance
* Constructor initializes balance
* Method:

  * `calculateInterest()` (overridden in subclasses)

---

### 🔹 SavingsAccount

* Inherits `BankAccount`
* Applies **5% interest rate**
* Overrides `calculateInterest()`

---

### 🔹 CurrentAccount

* Inherits `BankAccount`
* Applies **3% interest rate**
* Overrides `calculateInterest()`

---

## 🧠 OOP Concepts Used

✔ Inheritance
✔ Method Overriding
✔ Constructor Chaining (`super`)
✔ Runtime Polymorphism

---

## ▶️ Program Flow

1. Base class holds common data (balance)
2. Subclasses define their own interest logic
3. `main()` method creates objects and calls `calculateInterest()`
4. Correct interest is displayed based on account type

---

## 🖥️ Sample Output

```
Savings Account : Interest : 750.0
Current Account : Interest : 300.0
```

---

## 🚀 How to Run

1. Clone the repository
2. Open the project in any Java IDE
3. Compile the program:

   ```
   javac BankInterestCalculationApp.java
   ```
4. Run the program:

   ```
   java BankInterestCalculationApp
   ```

---

## 🔧 Possible Enhancements

* Make `BankAccount` an abstract class
* Add more account types (FD, RD, Loan)
* Accept user input using `Scanner`
* Store accounts using collections
* Display annual vs monthly interest

---

## 📚 Learning Outcome

This project helps in understanding how:

* Inheritance avoids code duplication
* Child classes customize behavior
* Java OOP concepts apply to real-world problems

---

## 👨‍💻 Author

Siddharth Jadhav, 
Java & Web Development Learner

---

⭐ If you found this project useful, don’t forget to star the repository!
