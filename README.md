# 💧 Water Tank Management System

A Java-based water tank management system demonstrating **Object-Oriented Programming** principles through abstraction, inheritance, and polymorphism.

---

## 📋 Description

This program simulates a water tank management system using abstract classes and methods in Java. Users can interact with different types of water tanks through a graphical user interface (GUI) built with `JOptionPane`.

### Key Features:
- 🏠 **HomeTank**: Small household tank (200L capacity)
- 🏢 **BuildingTank**: Large building tank (1000L capacity)
- ➕ **Fill Tank**: Add water to your tank
- ➖ **Use Water**: Consume water from your tank
- 📊 **Check Status**: Monitor tank level (Empty/In Use/Full)
- 🔄 **Smart Validation**: Handles overfilling and insufficient water scenarios
- 🛑 **Auto-termination**: Program ends when tank is completely full or empty

---

## 🎯 Learning Objectives

This project demonstrates the following OOP concepts:

| Concept | Implementation |
|---------|----------------|
| **Abstraction** | Abstract `WaterTank` class with abstract methods |
| **Inheritance** | `HomeTank` and `BuildingTank` extend `WaterTank` |
| **Polymorphism** | Subclasses provide their own implementation of abstract methods |
| **Encapsulation** | Protected fields with public getter methods |

---

## 🗂️ Project Structure

```
water-tank-program/
│
├── 📄 WaterTank.java          # Abstract base class
├── 📄 HomeTank.java           # Home tank implementation (200L)
├── 📄 BuildingTank.java       # Building tank implementation (1000L)
├── 📄 WaterTankProgram.java   # Main program with GUI
└── 📄 README.md               # Documentation
```

---

## 🚀 How to Run

### Prerequisites
- Java JDK 8 or higher installed
- Command line or terminal access

### Steps

1. **Clone the repository**
   ```bash
   git clone https://github.com/yourusername/water-tank-program.git
   cd water-tank-program
   ```

2. **Compile all Java files**
   ```bash
   javac WaterTank.java HomeTank.java BuildingTank.java WaterTankProgram.java
   ```

3. **Run the program**
   ```bash
   java WaterTankProgram
   ```

---

## 💻 Usage

### Step-by-Step Flow

1. **Select Tank Type**
   - Choose between HomeTank (200L) or BuildingTank (1000L)

2. **Perform Operations**
   - **Fill Tank**: Add water (in liters)
   - **Use Water**: Remove water (in liters)
   - **Check Status**: View current tank status
   - **Exit**: Close the program manually

3. **Program Ends Automatically**
   - When tank becomes completely **full** ✅
   - When tank becomes completely **empty** 🚫

---

## 📸 Program Screenshots

### 1. Tank Selection
<img width="419" height="166" alt="image" src="https://github.com/user-attachments/assets/602d0c85-e687-432a-adde-09b3e6930ed2" />


*Select between HomeTank (200L) or BuildingTank (1000L)*

---

### 2. Operations Menu
<img width="577" height="170" alt="image" src="https://github.com/user-attachments/assets/5b95b707-7e31-4a9d-9f4a-78d9d7d06fe4" />


*Main menu showing Fill Tank, Use Water, Check Status, and Exit options*

---

### 3. Fill Tank Operation
<img width="391" height="168" alt="image" src="https://github.com/user-attachments/assets/aecd7d1b-f117-452c-b786-06515c8c718a" />
<img width="329" height="171" alt="image" src="https://github.com/user-attachments/assets/b0450530-b323-49ec-9ba9-0b1ee985d951" />



*Adding water to the tank with updated level display*

---

### 4. Use Water Operation
<img width="392" height="173" alt="image" src="https://github.com/user-attachments/assets/7943a757-1d49-4274-ac5c-08c1ae363235" />
<img width="324" height="170" alt="image" src="https://github.com/user-attachments/assets/df8c6cb9-c402-4352-9187-1868217e8ccb" />



*Consuming water from the tank*

---

### 5. Status Check


*Displaying tank status: Empty, In Use, or Full*

---

### 6. Program Termination


*Automatic termination when tank is full or empty*

---

## 📝 Sample Output

```
╔════════════════════════════════════════╗
║    WATER TANK MANAGEMENT SYSTEM        ║
╚════════════════════════════════════════╝

Enter type of tank: 
(1) HomeTank (2) BuildingTank
→ User selects: 1

✓ HomeTank selected (Capacity: 200 liters)

─────────────────────────────────────────
Operation: Fill Tank
Enter liters to fill: 50
✓ 50 liters added
Current level: 50/200 liters
─────────────────────────────────────────

Operation: Use Water
Enter liters to use: 20
✓ 20 liters used
Current level: 30/200 liters
─────────────────────────────────────────

Operation: Check Status
Status: Tank is In Use
Current Level: 30/200 liters
─────────────────────────────────────────

... Operations continue ...

─────────────────────────────────────────
🎉 Tank is Full! Program ended.
Final Level: 200/200 liters
─────────────────────────────────────────
```

---

## 🔧 Code Highlights

### Abstract Class Structure
```java
public abstract class WaterTank {
    protected int capacity;
    protected int currentLevel;
    
    // Abstract methods
    public abstract void fillTank(int liters);
    public abstract void useWater(int liters);
    public abstract String checkStatus();
}
```

### Concrete Implementation Example
```java
public class HomeTank extends WaterTank {
    public HomeTank() {
        super(200); // 200L capacity
    }
    
    @Override
    public void fillTank(int liters) {
        // Implementation with validation
    }
}
```

---

## ✨ Features Checklist

- [x] Abstract class with abstract methods
- [x] Two concrete subclasses (HomeTank & BuildingTank)
- [x] JOptionPane GUI for all user interactions
- [x] Fill tank operation with overflow handling
- [x] Use water operation with underflow handling
- [x] Status checking (Empty/In Use/Full)
- [x] Auto-termination on full or empty tank
- [x] Input validation and error handling
- [x] User-friendly dialog messages

---

## 🎓 Assignment Requirements Met

| Requirement | Status |
|-------------|--------|
| Abstract class `WaterTank` | ✅ |
| Abstract methods (fillTank, useWater, checkStatus) | ✅ |
| Two subclasses (HomeTank, BuildingTank) | ✅ |
| JOptionPane for I/O | ✅ |
| Tank selection feature | ✅ |
| Fill and use water operations | ✅ |
| Status display | ✅ |
| Auto-termination on full/empty | ✅ |
| GitHub submission with README | ✅ |
| Screenshots included | ✅ |

---

## 🤝 Contributing

This is an educational project. Feel free to fork and modify for learning purposes!

---

## 👨‍💻 Author

** JIM PAOLO PENDON **  
📧 Email: j.pendon.558243@umindanao.edu.ph  
🎓 Course: Bachelor Of Science in Computer Science  
📅 Date: October 2025

---

## 📄 License

This project is created for educational purposes.

---

## 🙏 Acknowledgments

- Created as part of Java Programming coursework
- Demonstrates OOP principles: Abstraction, Inheritance, Polymorphism, Encapsulation

---

<div align="center">

### ⭐ If you found this helpful, please star this repository!

**Made with ☕ and Java**

</div>
