# Generic Library Catalog System (Java)

A console-based library management system built in Java using generics and object-oriented programming principles.  
This project demonstrates CRUD operations, data abstraction, and generic type handling for scalable system design.

---

## 🚀 Features

- Add new library items (books, etc.)
- Remove items by ID
- Search for items by ID
- Display full catalog
- Supports generic item IDs (Integer, String, etc.)
- Simple CLI-based menu system

---

## 🧠 Concepts Used

- Object-Oriented Programming (OOP)
- Java Generics
- Encapsulation
- Collections and data handling
- Console-based user interaction (Scanner input)
- Modular class design

---

## 🏗️ Project Structure

genericLibraryCatalog/
│
├── LibraryItem.java   # Generic class representing a library item
├── Catalog.java       # Handles storage and operations on items
├── Main.java          # CLI interface for user interaction

---

## 🧩 How It Works

Each library item is stored as a `LibraryItem<T>` object, where `T` represents a flexible ID type (e.g., Integer or String).

The `Catalog` class manages a collection of these items and provides core operations such as:
- Adding items
- Removing items
- Searching items
- Displaying all items

The `Main` class provides a simple menu-driven interface for interacting with the system.

---

## ▶️ How to Run

1. Clone the repository:
```bash
git clone https://github.com/your-username/library-catalog.git
```

2. Navigate into the project folder:
```bash
cd library-catalog
```

3. Compile the Java files:
```bash
javac genericLibraryCatalog/*.java
```

4. Run the program:
```bash
java genericLibraryCatalog.Main
```

---

## 📌 Example Usage

```
===== Library Catalog Menu =====
1. Add Item
2. Remove Item
3. View Item
4. View Catalog
5. Exit
```

---

## 🎯 Learning Outcomes

This project helped reinforce:
- Designing modular Java applications
- Using generics for flexible data structures
- Building interactive CLI applications
- Implementing basic data management logic

---

## 📄 Future Improvements

- Add persistent storage (file or database)
- Add GUI using JavaFX or Swing
- Add search by title/author
- Improve error handling and validation
- Expand item types (DVDs, journals, etc.)

---

## 🧑‍💻 Author coding-collab03

Built as a personal Java learning project focused on strengthening OOP and system design fundamentals.
