
# LinearHashTable - Robin Hood Hashing

## Assignment Instructions

In a Linear Probing HashTable when an item is added, it may be placed in a cell in the array that is not its hash value. The displacement of an item is the number of cells it is displaced from its hash value.

Modify LinearHashTable.java so that when an item probes a cell that is already occupied, the item (of the two) with the larger current displacement gets the cell and the other item is moved one entry to the right (where the rule is repeated).

In your main method compare the time it takes for both LinearHashTable and your modified version to add the first N numbers to a HashTable and then remove them all.

What is the complexity of each version of LinearHashTable? Justify your answer.

**Hint:** Work through the case by hand where the array is [1, 2, 3, nil, nil, nil, nil], hash(1) = 0, hash(2) = 0, hash(3) = 2, and hash(4) = 1. What happens when add(4) is called?

## Project Overview

This Java program compares regular linear probing with a modified version called Robin Hood Hashing.

The original version moves an incoming element to the next available cell when a collision occurs. The modified version compares the displacement of both elements and gives the occupied cell to the element with the larger displacement.

The purpose of this modification is to distribute displacement more evenly among the elements in the hash table.

## Project Structure

```text
Robin Hood Hashing/
├── ods/
│   ├── LinearHashTable.java
│   ├── RobinHoodHashTable.java
│   ├── Factory.java
│   └── USet.java
├── Main.java
└── README.md
```

## Project Files

- `LinearHashTable.java` - Implements regular linear probing.
- `RobinHoodHashTable.java` - Implements the modified displacement-based linear probing.
- `Factory.java` - Handles generic array creation.
- `USet.java` - Defines the unordered set interface.
- `Main.java` - Measures and compares the performance of both hash tables.
- `README.md` - Project documentation.

## Displacement Example

The initial hash table is:

```text
Index:  0  1  2   3    4    5    6
Array: [1, 2, 3, nil, nil, nil, nil]
```

The hash values are:

| Element | Hash Value |
| --- | --- |
| 1 | 0 |
| 2 | 0 |
| 3 | 2 |
| 4 | 1 |

### Step 1: Add Element 4

Element 4 starts at index 1 because hash(4) = 1.

Index 1 is occupied by element 2.

- Displacement of element 4: 1 - 1 = 0
- Displacement of element 2: 1 - 0 = 1

Element 2 has a larger displacement, so it stays in its current position. Element 4 moves to index 2.

### Step 2: Compare at Index 2

Index 2 is occupied by element 3.

- Displacement of element 4: 2 - 1 = 1
- Displacement of element 3: 2 - 2 = 0

Element 4 has a larger displacement, so it takes the position of element 3.

### Step 3: Move Element 3

Element 3 moves to index 3. Since index 3 is empty, element 3 is inserted there.

### Final Modified Hash Table

```text
Index:  0  1  2  3   4    5    6
Array: [1, 2, 4, 3, nil, nil, nil]
```

### Final Regular Linear Hash Table

```text
Index:  0  1  2  3   4    5    6
Array: [1, 2, 3, 4, nil, nil, nil]
```

The modified version gives elements with larger displacements priority over elements that are closer to their original hash values.

## How to Run

Open PowerShell in the Robin Hood Hashing folder.

### Step 1: Compile the Java Files

```powershell
javac ods/USet.java ods/Factory.java ods/LinearHashTable.java ods/RobinHoodHashTable.java Main.java
```

### Step 2: Run the Program

```powershell
java Main
```

## Performance Testing

Both hash tables are tested using the following input sizes:

- N = 10,000
- N = 20,000
- N = 40,000
- N = 80,000

For each input size, the program adds the integers from 0 to N - 1 and then removes all of them.

The program uses System.nanoTime() to measure insertion time, removal time, and total execution time.

It also performs a JVM warm-up before collecting the timing results.

## Timing Results

All execution times are measured in milliseconds.

### Original LinearHashTable

| N | Add Time (ms) | Remove Time (ms) | Total Time (ms) |
| ---: | ---: | ---: | ---: |
| 10,000 | TBD | TBD | TBD |
| 20,000 | TBD | TBD | TBD |
| 40,000 | TBD | TBD | TBD |
| 80,000 | TBD | TBD | TBD |

### Modified RobinHoodHashTable

| N | Add Time (ms) | Remove Time (ms) | Total Time (ms) |
| ---: | ---: | ---: | ---: |
| 10,000 | TBD | TBD | TBD |
| 20,000 | TBD | TBD | TBD |
| 40,000 | TBD | TBD | TBD |
| 80,000 | TBD | TBD | TBD |

## Time Complexity

| Operation | Original LinearHashTable | RobinHoodHashTable |
| --- | --- | --- |
| Find (Expected) | O(1) | O(1) |
| Add (Expected Amortized) | O(1) | O(1) |
| Remove (Expected Amortized) | O(1) | O(1) |
| Adding N Elements (Expected) | O(N) | O(N) |
| Removing N Elements (Expected) | O(N) | O(N) |
| Total Expected Time | O(N) | O(N) |
| Total Worst-Case Time | O(N²) | O(N²) |
| Space Complexity | O(N) | O(N) |

## Complexity Justification

Both the original LinearHashTable and the modified version have an expected time complexity of O(N) when adding N elements and then removing them all. This is because each insertion and removal takes expected constant amortized time, assuming a good distribution of hash values.

The main difference between the two versions is how they handle collisions. The original version moves the incoming element to the next available cell, while the modified version compares the displacement of both elements. The element with the larger displacement gets the cell, and the other element continues probing.

Although the modified version helps distribute displacement more evenly, it also performs additional comparisons, hash calculations, and swaps. Because of this, it is not necessarily faster than the original version.

Both versions can still have a worst-case time complexity of O(N²) if many collisions occur and each operation has to search through a large portion of the hash table.

## Data Structures and Concepts Used

- Hash Tables
- Linear Probing
- Robin Hood Hashing
- Tabulation Hashing
- Hash Codes
- Displacement
- Collision Handling
- Deleted Entry Markers
- Dynamic Resizing
- Generic Classes
- Inheritance
- Interfaces
- Amortized Analysis
- Execution Time Measurement

## Implementation Notes

- Both versions use the same hash function.
- The modified version extends LinearHashTable.
- Displacement calculations account for wrapping around the array.
- Both versions reuse deleted entries.
- The hash table is resized to maintain efficient operations.
- The final size of both hash tables should be zero.
- The original textbook implementation was simplified by generating the tabulation hashing constants rather than hard-coding them.
- The modified version retains the original search and removal methods.
- Actual execution times may vary depending on JVM warm-up and system performance.

## Course Information

- **Course:** Data Structures
- **Week:** Week 6
- **Topic:** Hash Tables and Hash Codes
- **Programming Language:** Java
- **Textbook:** Open Data Structures (Java)
