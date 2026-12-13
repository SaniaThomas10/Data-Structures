
# Word Frequency - ChainedHashTable

## Assignment Instructions

Use a ChainedHashTable of Pairs and use it to count frequencies of words in Pride and Prejudice.

1. Create a Pair<T, S> class with two members: T key and S value.

   Hint: You will have to implement hashCode(). It's probably best just to use T's hashCode.

2. Create a ChainedHashTable of Pair<String, Integer>'s. In your Main class's static main method, fill the HashTable with the first N words in Pride and Prejudice. Each word should be paired with its frequency, the number of times it appears in the book. Please leave punctuation in.

   - Measure the time it takes to fill the HashTable where N = 10,000, 20,000, 40,000, and 80,000.
   - What is the complexity of adding N word-frequency Pairs (with duplicates) to a HashTable? Refer to the timing results to justify your answer.

3. Use your main method to print the words husband, wife, Elizabeth, and Darcy and their frequencies in the entire book (where they appear without punctuation).

[Download Pride and Prejudice (pride.txt)](https://ncf.instructure.com/courses/11728/files/1045916/download?download_frd=1)

## Project Overview

This Java program uses a ChainedHashTable to count word frequencies in Pride and Prejudice. Each word is stored as a Pair containing the word as its key and its frequency as its value.

If a word already exists in the hash table, its frequency is increased by one instead of creating a duplicate entry.

## Project Files

- `Pair.java` - Stores a generic key and value.
- `ChainedHashTable.java` - Implements a hash table using separate chaining.
- `Main.java` - Reads the book, counts word frequencies, and measures execution times.
- `pride.txt` - The text of Pride and Prejudice.
- `README.md` - Project documentation.

## How to Run

Open PowerShell in the project folder.

### Step 1: Compile the Java Files

```powershell
javac Pair.java ChainedHashTable.java Main.java
```

### Step 2: Run the Program

```powershell
java Main
```

## Word Frequency Timing Results

| Number of Words (N) | Execution Time (ms) |
| --- | ---: |
| 10,000 | 118.356 |
| 20,000 | 52.012 |
| 40,000 | 61.885 |
| 80,000 | 73.255 |

## Time Complexity

The expected time complexity of adding N word-frequency pairs to a ChainedHashTable is O(N). Each time a word is read, the program checks whether it already exists in the hash table. If it does, its frequency is increased by one. Otherwise, a new pair is added.

Since finding and adding elements in a ChainedHashTable take expected constant amortized time, processing N words takes expected linear time, assuming a good hash distribution and bounded word lengths.

My timing results show that processing 10,000 words took 118.356 milliseconds, while processing 20,000 words took only 52.012 milliseconds. This difference may be caused by Java's JVM warming up during the first test.

After the first test, the execution time gradually increased as the number of words increased. Processing 40,000 words took 61.885 milliseconds, and processing 80,000 words took 73.255 milliseconds.

Although the execution times did not increase proportionally, the results are consistent with efficient hash table operations. The results alone do not prove linear complexity, but the expected O(N) complexity is supported by how the hash table processes each word.

## Word Frequencies

The following results were obtained after processing the entire book.

| Word | Frequency |
| --- | ---: |
| husband | 19 |
| wife | 23 |
| Elizabeth | 393 |
| Darcy | 214 |

## Program Output

```text
Word Frequency Timing Results
-----------------------------
N = 10,000 | Time = 118.356 ms
N = 20,000 | Time = 52.012 ms
N = 40,000 | Time = 61.885 ms
N = 80,000 | Time = 73.255 ms

Word Frequencies
-----------------------------
husband: 19
wife: 23
Elizabeth: 393
Darcy: 214
```

## How It Works

1. Read words from pride.txt using a Scanner.
2. Create a Pair containing the word and its frequency.
3. Use the word's hash code to determine its bucket.
4. Search the bucket to see whether the word already exists.
5. If the word exists, increase its frequency.
6. Otherwise, add a new Pair with a frequency of 1.
7. Repeat until the requested number of words has been processed.
8. Print the execution times and requested word frequencies.

## Data Structures and Concepts Used

- ChainedHashTable
- Separate Chaining
- Hash Codes
- Generic Classes
- Key-Value Pairs
- Collision Handling
- Hash Table Resizing
- File Reading
- Execution Time Measurement
- Time Complexity

## Notes

- Punctuation is preserved when reading words.
- Word matching is case-sensitive.
- Words such as Darcy, Darcy. and Darcy, are treated as different keys.
- Duplicate words increase the frequency of an existing Pair.
- Execution times include reading the file and processing the words.
- Execution times may vary due to JVM warm-up and system performance.

## Course Information

- **Course:** Data Structures
- **Week:** Week 6
- **Topic:** Hash Tables and Hash Codes
- **Programming Language:** Java
