
# Password Checker

## Assignment Instructions

**Password checker.** Write a program that reads in a string from the command line and a dictionary of words from standard input, and checks whether it is a "good" password.

Here, assume "good" means that it:

1. Is at least 8 characters long.
2. Is not a word in the dictionary.
3. Is not a word in the dictionary followed by a digit 0-9 (e.g., hello5).
4. Is not two words separated by a digit (e.g., hello2world).

[Download Dictionary (words.txt)](https://ncf.instructure.com/courses/11728/files/1045888/download?download_frd=1)

## Project Overview

This Java program checks whether a password meets the four requirements listed in the assignment. It uses a HashSet to store dictionary words and efficiently determine whether a password contains dictionary words in prohibited patterns.

## Project Files

- `PasswordChecker.java` — Java source code.
- `words.txt` — Dictionary of words.
- `README.md` — Project documentation.

## Requirements

- Java Development Kit (JDK)
- PowerShell
- Dictionary file (`words.txt`)

## How to Run

Open PowerShell in the Password Checker folder.

### Step 1: Compile the Program

```powershell
javac PasswordChecker.java
```

### Step 2: Run the Program

```powershell
Get-Content words.txt | java PasswordChecker hello2world
```

Replace `hello2world` with any password you want to test.

### Expected Output

```text
Bad password
```

## Example Tests

| Password | Expected Result | Reason |
| --- | --- | --- |
| `hello` | Bad password | Fewer than 8 characters |
| `computer` | Bad password | Dictionary word |
| `computer5` | Bad password | Dictionary word followed by a digit |
| `hello2world` | Bad password | Two dictionary words separated by a digit |
| `Xyz!92abc` | Good password | Meets all four requirements |

Results depend on the contents of the dictionary.

## How It Works

1. The program receives a password through a command-line argument.
2. A Scanner reads the dictionary from standard input.
3. Each dictionary word is stored in a HashSet.
4. The program checks the password against all four requirements.
5. If any requirement is violated, the program displays `Bad password`.
6. If all requirements are satisfied, the program displays `Good password`.

## Why Use a HashSet?

A HashSet allows the program to check whether a word exists in the dictionary without searching through every word individually.

HashSet lookups have an expected time complexity of O(1), excluding the cost of hashing the string. This makes checking dictionary words more efficient than performing a linear search.

## Data Structures and Concepts Used

- Hash Tables
- Hash Codes
- HashSet
- String Manipulation
- Loops
- Conditional Statements
- Standard Input
- Command-Line Arguments
- Time Complexity

## Notes

- Dictionary matching is case-sensitive.
- The program uses `Character.isDigit()`, which recognizes Unicode digits in addition to digits 0-9.
- This program is an educational password checker, not a complete password security system.

## Course Information

- **Course:** Data Structures
- **Week:** Week 6
- **Topic:** Hash Tables and Hash Codes
- **Programming Language:** Java
