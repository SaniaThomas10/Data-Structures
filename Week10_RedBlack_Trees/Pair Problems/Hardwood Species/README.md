
# UVa 10226 - Hardwood Species

## Problem

[Hardwood Species - UVa Online Judge](https://onlinejudge.org/index.php?option=onlinejudge&Itemid=8&page=show_problem&problem=1167)

Time Limit: 3 seconds

The goal of this problem is to determine the percentage of the total tree population represented by each species. The input contains a list of tree species, with one tree listed per line.

There can be up to 1,000,000 trees and 10,000 different species. Each species name can contain up to 30 characters.

The program must print each species in alphabetical order, followed by its percentage of the total population rounded to four decimal places.

## 1. Describe a Solution Using a Tree Data Structure

For my solution, I decided to use Java's TreeMap, which is implemented using a red-black tree.

The TreeMap stores the species name as the key and the number of times that species appears as the value.

As I read each line of the input, I check whether the species already exists in the TreeMap. If it does, I increase its count by one. If it does not exist, I insert the species with a count of one.

I also keep track of the total number of trees that have been read.

Once all the trees have been counted, I calculate the percentage of each species using the following formula:

Percentage = (Species Count / Total Trees) * 100

One of the main reasons I chose TreeMap is that it automatically keeps its keys in sorted order. Since the problem requires the species to be printed alphabetically, I do not need to perform an additional sorting operation.

## 1.1 Complexity Analysis

Let:

- n = total number of trees
- m = number of unique species

Since TreeMap uses a balanced binary search tree, finding, inserting, and updating a species takes O(log m) time when m is at least 2.

The program must process all n trees, so the counting process takes O(n log(m + 1)) time.

After counting the trees, the program goes through the m unique species to calculate and print their percentages. This takes O(m) time.

| Operation | Time Complexity |
|-----------|-----------------|
| Find a species | O(log(m + 1)) |
| Insert or update a species | O(log(m + 1)) |
| Process all trees | O(n log(m + 1)) |
| Print all species | O(m) |
| Total | O(n log(m + 1) + m) |

The space complexity is O(m) because the TreeMap only stores the unique species and their counts rather than storing every individual tree.

These complexities assume that species names have a bounded length, which is reasonable because the problem limits names to 30 characters.

## 1.2 Estimated Execution Time

According to the problem, the maximum input contains:

- 1,000,000 trees
- 10,000 unique species
- A maximum species name length of 30 characters
- A time limit of 3 seconds

For a nearly perfectly balanced binary search tree containing 10,000 unique species, the approximate number of comparisons needed to locate a species is:

log2(10,000) = 13.29

Using this as an approximate number of comparisons for each tree, the total number of comparisons would be:

1,000,000 * 13.29 = 13,290,000 comparisons

If a computer can perform approximately 10 million to 50 million tree-node comparisons per second, the estimated comparison time would be:

13,290,000 / 50,000,000 = 0.27 seconds

13,290,000 / 10,000,000 = 1.33 seconds

However, the program also needs time to read the input, compare strings, update counts, calculate percentages, and print the results.

Taking these additional operations into consideration, I would estimate that the program could take approximately 0.5 to 3 seconds to process a maximum-sized test case on a reasonably fast computer.

This is only an estimate based on assumed processing speeds. A red-black tree is not always perfectly balanced, and the actual execution time depends on the computer, input data, and Java runtime environment.

To help improve performance, I used BufferedReader and buffered output instead of Scanner.

## 1.3 Implementation and Testing

The solution was implemented in Java using the following:

- TreeMap to store species names and counts.
- BufferedReader to efficiently read the input.
- PrintWriter and BufferedWriter to efficiently print the results.
- Locale.US to ensure percentages use a decimal point.
- The merge() method to insert new species or update existing counts.

The following line handles counting each species:

```java
trees.merge(line, 1, Integer::sum);
```

If the species does not already exist in the TreeMap, it is inserted with a count of one. Otherwise, its existing count is increased by one.

### Sample Input

```text
1

Red Alder
Ash
Aspen
Basswood
Ash
Beech
Yellow Birch
Ash
Cherry
Cottonwood
Ash
Cypress
Red Elm
Gum
Hackberry
White Oak
Hickory
Pecan
Hard Maple
White Oak
Soft Maple
Red Oak
Red Oak
White Oak
Poplan
Sassafras
Sycamore
Black Walnut
Willow
```

### Actual Output

```text
Ash 13.7931
Aspen 3.4483
Basswood 3.4483
Beech 3.4483
Black Walnut 3.4483
Cherry 3.4483
Cottonwood 3.4483
Cypress 3.4483
Gum 3.4483
Hackberry 3.4483
Hard Maple 3.4483
Hickory 3.4483
Pecan 3.4483
Poplan 3.4483
Red Alder 3.4483
Red Elm 3.4483
Red Oak 6.8966
Sassafras 3.4483
Soft Maple 3.4483
Sycamore 3.4483
White Oak 10.3448
Willow 3.4483
Yellow Birch 3.4483
```

The sample input contained 29 trees and 23 unique species.

For example, Ash appeared four times, so its percentage was calculated as:

(4 / 29) * 100 = 13.7931%

White Oak appeared three times:

(3 / 29) * 100 = 10.3448%

Red Oak appeared twice:

(2 / 29) * 100 = 6.8966%

The remaining species appeared once, representing 3.4483% of the total population each.

### Testing Results

| Test | Result |
|------|--------|
| Java compilation | Passed |
| Sample input | Passed |
| Species counting | Passed |
| Percentage calculations | Passed |
| Alphabetical ordering | Passed |
| Four decimal place formatting | Passed |
| Matching expected output | Passed |

The output from my program matched the expected output provided by UVa exactly.

### Problems Encountered

During my initial test, I received a NumberFormatException because the program attempted to convert an empty line into an integer.

To fix this, I updated the program to skip any unexpected blank lines before reading the number of test cases.

After making this change, the program successfully processed the sample input and produced the correct output.

### UVa Judge Submission

Problem: 10226 - Hardwood Species

Programming Language: Java

Submission Status: Pending

Judge Response: Not yet recorded

The program has been successfully tested locally. The official UVa Judge response still needs to be recorded.

## 2. Describe a Solution Using an Array and a Hash

Another way to solve this problem would be to use a HashMap along with an array.

Instead of storing the species in a balanced binary search tree, I would use a HashMap to store each species name and its count.

Every time a species is read, I would use the HashMap to determine whether the species already exists. If it exists, I would increase its count. Otherwise, I would insert it with a count of one.

The advantage of using a HashMap is that searching, inserting, and updating elements takes expected constant time.

However, unlike a TreeMap, a HashMap does not automatically keep its keys in alphabetical order.

To solve this issue, after counting all the species, I would copy the unique species names into an array.

```java
String[] species = trees.keySet().toArray(new String[0]);
```

I would then sort the array alphabetically using:

```java
Arrays.sort(species);
```

Finally, I would go through the sorted array, retrieve each species' count from the HashMap, calculate its percentage, and print the results.

### Complexity Analysis

Let:

- n = total number of trees
- m = number of unique species

Since HashMap operations take expected O(1) time under normal hashing assumptions, counting all n trees would take expected O(n) time.

Copying the unique species into an array would take O(m) time.

Sorting the array would take O(m log m) time.

Finally, retrieving the counts and printing the percentages would take expected O(m) time.

| Operation | Time Complexity |
|-----------|-----------------|
| Find a species | O(1) expected |
| Insert or update a species | O(1) expected amortized |
| Process all trees | O(n) expected |
| Copy species into an array | O(m) |
| Sort the array | O(m log m) |
| Print all species | O(m) expected |
| Total | O(n + m log m) expected |

The space complexity would be O(m) because both the HashMap and the array only need to store information about the unique species.

### Comparing the Two Solutions

| Feature | TreeMap | HashMap and Array |
|---------|---------|-------------------|
| Data structure | Red-black tree | Hash table and array |
| Finding a species | O(log(m + 1)) | O(1) expected |
| Counting all trees | O(n log(m + 1)) | O(n) expected |
| Additional sorting | Not required | O(m log m) |
| Total time | O(n log(m + 1) + m) | O(n + m log m) expected |
| Space complexity | O(m) | O(m) |

I believe the HashMap and array solution could be more efficient for large inputs because the program would not need to search through a balanced binary search tree every time a species is encountered.

With a maximum of 1,000,000 trees and only 10,000 unique species, it would be more efficient in theory to count all the trees using hashing and then sort only the unique species.

However, the TreeMap solution has the advantage of automatically maintaining alphabetical order and providing guaranteed logarithmic performance.

The HashMap and array solution was analyzed but not implemented because its implementation and performance comparison were optional extra credit.

## Folder Structure

```text
Hardwood Species/
├── Solution/
│   └── Main.java
├── input.txt
└── README.md
```

## How to Compile and Run

From inside the Hardwood Species folder, run:

```powershell
cd Solution
javac Main.java
cmd /c "java Main < ..\input.txt"
```

If you are already inside the Solution folder, only run:

```powershell
javac Main.java
cmd /c "java Main < ..\input.txt"
```

## Conclusion

This exercise helped me understand how different data structures can be used to solve the same problem.

Using a TreeMap made the solution straightforward because I was able to count the species while automatically keeping them in alphabetical order. Since TreeMap uses a red-black tree, the program can efficiently handle a large number of species without the tree becoming completely unbalanced.

I also learned that using a HashMap and an array could potentially provide better performance because the counting process would take expected linear time, and only the unique species would need to be sorted.

Overall, both approaches provide efficient ways to solve the problem, but they handle counting and sorting differently.

My TreeMap implementation successfully compiled, ran, and produced the exact expected sample output.
