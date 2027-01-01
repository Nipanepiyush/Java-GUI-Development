# Java-GUI-Development

A collection of Java desktop GUI applications built with **AWT** and **Swing**.

---

## 1. FOODIFY — Restaurant Ordering & Billing System (`Swing`)

A desktop restaurant ordering and billing dashboard built with Java Swing (`FRONTEND/Resturant.java`).

![FOODIFY Restaurant Ordering & Billing Dashboard](screenshots/foodify-ui.jpg)

### Features
- **Menu Dashboard:** 6 food items with images, descriptions, and prices:
  - Pizza (Rs 400)
  - Burger (Rs 100)
  - Tea (Rs 10)
  - Noodles (Rs 150)
  - Chips (Rs 50)
  - Coffee (Rs 50)
- **Category Buttons:** Items, Pizza, Burger, Drinks, and Snacks
- **Order & Quantity Logic:** Prompts for quantity when clicking `BUY` on any item with validation
- **Bill Generation:** Generates an itemized receipt with current date, random bill number, item quantities, subtotals, and grand total
- **Action Controls:**
  - `ORDER` — Generates the formatted bill and displays order confirmation
  - `PAY` — Prompts for payment input
  - `CLEAR` — Clears the order bill area
  - `PRINT` — Sends the generated bill to the system print dialog
- **Window Handling:** Confirmation dialog on close

> **Note:** Menu and header icons currently load from local paths under `C:\JAVA REPO\Images\`. Update those paths if running on another machine.

### Compile & Run
```bash
cd FRONTEND
javac Resturant.java
java Resturant
```

---

## 2. String Studio — String Utility Application (`AWT`)

A Java AWT desktop GUI layout (`FRONTEND/StringUtiliy.java`) built with `Frame`, `Label`, `TextArea`, `Panel`, and `Button` components.

### Features (UI Layout)
- Input workspace for text entry
- Operation buttons:
  - Toggle Case
  - Reverse String
  - Count Words
  - Longest Word Finder
  - Frequency Count
  - ASCII Finder
  - Vowels/Consonants
  - String Length
  - String Palindrome
- Output result display area

> **Note:** Currently includes the AWT front-end layout; button event-handling logic is not yet wired up.

### Compile & Run
```bash
cd FRONTEND
javac StringUtiliy.java
java StringUtiliy
```

---

## Project Structure
```text
Java-GUI-Development/
├── FRONTEND/
│   ├── Resturant.java
│   └── StringUtiliy.java
├── screenshots/
│   └── foodify-ui.jpg
├── .gitignore
└── README.md
```

## Requirements
- Java Development Kit (JDK 8 or later)
