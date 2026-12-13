
# UVa 11286 - Conformity

## Assignment Problem

[Online Judge - Conformity](https://onlinejudge.org/index.php?option=onlinejudge&page=show_problem&problem=2261)

## Problem Description

Each student selects five courses. The goal is to determine how many students selected the most popular combination of courses.

The order in which the courses are selected does not matter. If multiple course combinations are tied for the highest popularity, the total number of students who selected those combinations must be returned.

The program continues processing test cases until the input contains 0.

## Project Overview

This Java program uses a HashMap to store course combinations and their frequencies.

Each student's five course numbers are sorted before being stored as a key in the HashMap. This ensures that students who select the same courses in different orders are counted together.

## Project Structure

```text
Conformity/
├── Main.java
├── input.txt
└── README.md
```

## Project Files

- `Main.java` - Java implementation of the solution.
- `input.txt` - Sample input used to test the program.
- `README.md` - Project documentation.

## Example Input

```text
3
100 101 102 103 488
100 200 300 101 102
103 102 101 488 100
3
200 202 204 206 208
123 234 345 456 321
100 200 300 400 444
0
```

## Expected Output

```text
2
3
```

## How to Run

Open PowerShell in the project folder.

### Step 1: Compile the Program

```powershell
javac Main.java
```

### Step 2: Run the Program

```powershell
Get-Content input.txt | java Main
```

## How It Works

1. Read the number of students.
2. Read each student's five course numbers.
3. Sort the five course numbers using Arrays.sort().
4. Convert the sorted array into a String.
5. Use the String as a key in the HashMap.
6. Increase the frequency of the course combination.
7. Keep track of the highest frequency.
8. Add together the frequencies of all combinations tied for the highest frequency.
9. Print the total number of students.
10. Repeat until the input contains 0.

## Example Walkthrough

Suppose three students select the following courses:

| Student | Course Selection |
| --- | --- |
| 1 | 100 101 102 103 488 |
| 2 | 100 200 300 101 102 |
| 3 | 103 102 101 488 100 |

After sorting each student's courses:

| Course Combination | Frequency |
| --- | ---: |
| [100, 101, 102, 103, 488] | 2 |
| [100, 101, 102, 200, 300] | 1 |

Students 1 and 3 selected the same combination of courses, even though they entered them in different orders.

The highest frequency is 2, so the program returns 2.

## Why Use a HashMap?

A HashMap allows the program to efficiently store course combinations and keep track of how many times each combination appears.

The key represents the sorted combination of courses, and the value represents its frequency.

Using a HashMap avoids having to compare every student's course selection with every other student's selection.

## Time Complexity

Let N represent the number of students in a test case.

| Operation | Time Complexity |
| --- | --- |
| Sorting five courses | O(1) |
| Creating a key | O(1) |
| HashMap lookup | O(1) expected |
| HashMap insertion | O(1) expected amortized |
| Processing N students | O(N) expected |
| Checking combination frequencies | O(N) |
| Overall expected time complexity | O(N) |
| Space complexity | O(N) |

## Complexity Justification

The expected time complexity of this program is O(N) because each student selects exactly five courses. Since the number of courses is fixed, sorting them takes constant time.

The program then uses a HashMap to check whether the combination already exists and updates its frequency. These operations take expected constant time.

After processing all the students, the program goes through the stored frequencies to determine how many students selected the most popular combinations.

Since the program processes N students and performs at most N frequency checks, the overall expected time complexity is O(N).

The space complexity is O(N) because, in the worst case, every student could select a different combination of courses.

## Data Structures and Concepts Used

- Hash Tables
- HashMap
- Hash Codes
- Key-Value Pairs
- Arrays
- Sorting
- Frequency Counting
- Standard Input
- Collision Handling
- Time Complexity
- Space Complexity

## Implementation Notes

- Course numbers are sorted to make their original order irrelevant.
- Duplicate course combinations increase the frequency of an existing key.
- Multiple combinations can be tied for the highest frequency.
- Java's built-in HashMap is used to implement the hash table.
- The program supports multiple test cases.
- The input value 0 terminates the program.

## Course Information

- **Course:** Data Structures
- **Week:** Week 6
- **Topic:** Hash Tables and Hash Codes
- **Programming Language:** Java
- **Problem:** UVa 11286 - Conformity
- **Platform:** Online Judge
