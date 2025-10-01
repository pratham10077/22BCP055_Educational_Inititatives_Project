# 22BCP055_Educational_Inititatives_Project

This repository contains assignments and implementations for **Design Patterns** and an additional **Astronaut Daily Schedule Organizer** program developed in Java using IntelliJ IDEA.

---

## 📂 Project Overview

The project demonstrates:
1. Six popular **Design Patterns** in Java.
2. A practical **Astronaut Daily Schedule Organizer** for managing daily tasks, designed as part of an educational assignment.

Each module is organized for clarity and can be run independently.

---

## 🟩 1. Design Pattern Implementations

Below are the six Design Patterns implemented:

### 1. Singleton Pattern
- Ensures only **one instance** of a class is created.
- Implemented with thread-safety in mind.  
- **Example:** A **Logger** class ensures all log messages use the same single instance.

---

### 2. Factory Pattern
- Provides a **centralized object creation** mechanism without exposing creation logic to the client.  
- **Example:** A **DocumentFactory** creates different document types like **PDF**, **Word**, and **Excel**.

---

### 3. Observer Pattern
- Allows objects (observers) to **subscribe** to and **react** to changes in another object (subject).  
- **Example:** A **NewsAgency** notifies all subscribed **news channels** when breaking news is published.

---

### 4. Adapter Pattern
- Acts as a **bridge** between two incompatible interfaces so they can work together.  
- **Example:** A **MediaPlayer Adapter** lets a basic player support additional formats like MP4 or VLC.

---

### 5. Strategy Pattern
- Defines a **family of algorithms** and lets you switch between them at runtime.  
- **Example:** A **PaymentStrategy** switches payment options such as **Credit Card** or **UPI** during checkout.

---

### 6. Decorator Pattern
- Dynamically **adds new behavior** to objects without altering their structure.  
- **Example:** A **MilkDecorator** adds milk to a basic coffee order while keeping the original coffee object intact.

---

## 🚀 2. Astronaut Daily Schedule Organizer

### Description
A console-based Java application that helps astronauts:
- **Add tasks** with descriptions and start/end times.
- **Check for scheduling conflicts** between tasks.
- **Notify conflicts** and display organized schedules.

### Features
- User-friendly input for managing tasks.
- Conflict detection logic to ensure no overlapping activities.
- Displays all tasks in a clear, organized format.

---

## 🛠️ Tools & Technologies
- **Language:** Java  
- **IDE:** IntelliJ IDEA  
- **Version Control:** Git & GitHub  

---

## 📁 Project Structure

22BCP055_Educational_Inititatives_Project/
│
├── DesignPatterns/
│ ├── Singleton/
│ └── Logger.java
│ │
│ ├── Factory/
│ │ ├── DocumentFactory.java
│ │ ├── Document.java 
│ │ └── FactoryDemo.java
│ │
│ ├── Observer/
│ │ ├── NewsAgency.java
│ │ ├── NewsChannel.java
│ │ ├── Observer.java
│ │ ├── Subject.java
│ │ └── ObserverDemo.java
│ │
│ ├── Adapter/
│ │ ├── MediaPlayer.java
│ │ ├── AudioPlayer.java
│ │ ├── VideoPlayer.java
│ │ ├── MediaAdapter.java
│ │ └── AdapterDemo.java
│ │
│ ├── Strategy/
│ │ ├── PaymentStrategy.java
│ │ ├── CreditCardPayment.java
│ │ ├── PayPalPayment.java
│ │ └── StrategyDemo.java
│ │
│ └── Decorator/
│ ├── Coffee.java
│ ├── SimpleCoffee.java
│ ├── MilkDecorator.java
│ ├── SugarDecorator.java
│ └── DecoratorDemo.java
│
└── Astronaut_Daily_Schedule_Organizer/
    ├── Task.java
    ├── ScheduleManager.java
    ├── ConflictNotifier.java
    ├── Main.java
    ├── TaskFactory.java
    └── TaskObserver.java



## ▶️ How to Run
1. Clone this repository:
   ```bash
   git clone https://github.com/<your-username>/22BCP055_Educational_Inititatives_Project.git
Open the project in IntelliJ IDEA.

Navigate to any design pattern folder or the Astronaut project folder.

Run the Main.java or corresponding demo files to test the implementations.
