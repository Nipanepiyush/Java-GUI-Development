# Java-GUI-Development

## String Studio — Java AWT String Utility Application

A Java AWT desktop GUI application built with `Frame`, `Label`, `TextArea`, `Panel`, and `Button` components.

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

> **Note:** Currently includes the AWT front-end layout (`FRONTEND/StringUtiliy.java`). Event-handling logic for the operation buttons is not yet wired up.

### Project Structure
```text
Java-GUI-Development/
├── FRONTEND/
│   └── StringUtiliy.java
├── .gitignore
└── README.md
```

### How to Compile and Run
```bash
cd FRONTEND
javac StringUtiliy.java
java StringUtiliy
```

### Requirements
- Java Development Kit (JDK 8 or later)
