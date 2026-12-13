
# UVa 11572 - Unique Snowflakes

## Problem

[Unique Snowflakes - UVa Online Judge](https://onlinejudge.org/index.php?option=com_onlinejudge&Itemid=8&page=show_problem&problem=2619)

Time Limit: 2 seconds

The goal of this problem is to find the largest possible package of snowflakes in which every snowflake is unique.

Each snowflake is represented by an integer. Two snowflakes with the same integer are considered identical. The snowflakes must be consecutive because the machine cannot skip snowflakes once it starts filling a package.

The input contains no more than 1,000,000 total snowflakes, and each snowflake ID ranges from 0 to 1,000,000,000.

## 1. Describe an O(n²) Solution and Analyze Its Complexity

One way to solve this problem would be to use a brute-force approach with an array and a HashSet.

First, I would store all the snowflakes in an array. I would then start at every possible index in the array and use a HashSet to keep track of the unique snowflakes encountered.

Starting at each index, I would continue moving through the array until I encountered a duplicate snowflake or reached the end of the array.

After checking each sequence, I would compare its length with the largest sequence found so far.

Once every possible starting position has been checked, I would return the maximum length.

### Complexity Analysis

Let n represent the total number of snowflakes in a test case.

In the worst case, every snowflake is unique. This means the first starting position would examine n snowflakes, the second would examine n - 1 snowflakes, and so on.

The total number of snowflakes examined would be:

n + (n - 1) + (n - 2) + ... + 1

This can be simplified to:

n(n + 1) / 2

For 1,000,000 snowflakes:

1,000,000(1,000,001) / 2 = 500,000,500,000

This means the program could examine approximately 500 billion snowflakes.

| Complexity | Result |
|------------|--------|
| Time Complexity | O(n²) expected on the worst-case input |
| Space Complexity | O(n) |

The time complexity assumes expected constant-time HashSet operations.

The space complexity is O(n) because the array stores all the snowflakes, and the HashSet could also contain up to n unique snowflakes.

This solution would not be practical for the two-second time limit because it repeatedly examines many of the same snowflakes.

## 2. Describe a Solution Faster Than O(n²)

A more efficient way to solve this problem is to use a sliding window along with a HashMap.

The HashMap stores each snowflake's ID as the key and its most recently encountered index as the value.

Instead of checking every possible starting position, I use two variables called left and right to represent the beginning and end of the current sequence.

As each snowflake is read, I check whether it has appeared before.

If the snowflake previously appeared inside the current window, I move the left boundary to the position immediately after its previous occurrence.

I then update the snowflake's most recent index in the HashMap and calculate the length of the current window.

Current Length = right - left + 1

I compare the current length with the maximum length found so far.

This allows the program to process every snowflake only once without repeatedly checking the same sequences.

### Example

Consider the following sequence:

[1, 2, 3, 2, 1]

| Snowflake | Current Window | Window Length | Maximum Length |
|-----------|----------------|---------------|----------------|
| 1 | [1] | 1 | 1 |
| 2 | [1, 2] | 2 | 2 |
| 3 | [1, 2, 3] | 3 | 3 |
| 2 | [3, 2] | 2 | 3 |
| 1 | [3, 2, 1] | 3 | 3 |

When the second occurrence of snowflake 2 is encountered, the left boundary moves past the first occurrence of 2.

This removes the duplicate from the current window while keeping the remaining consecutive snowflakes.

The largest possible package contains three unique snowflakes.

### Complexity Analysis

Let:

- n = total number of snowflakes in a test case
- m = number of distinct snowflake IDs

The HashMap allows the program to retrieve and update a snowflake's previous index in expected constant time, with insertion costs amortized over resizing.

Since each snowflake is processed once, the total expected time complexity is O(n).

| Operation | Time Complexity |
|-----------|-----------------|
| Retrieve previous index | O(1) expected |
| Update HashMap | O(1) expected amortized |
| Move window boundary | O(1) |
| Calculate window length | O(1) |
| Process all snowflakes | O(n) expected |

The auxiliary space complexity of the algorithm is O(m) because the HashMap stores one entry for each distinct snowflake ID encountered.

In the worst case, every snowflake is unique, making the space complexity O(n).

The implementation also buffers the output, requiring O(t) additional space for t test cases.

## 3. Implementation

I decided to implement the sliding window solution because it has a better time complexity than the brute-force solution.

The program uses:

- BufferedReader to efficiently read the input.
- HashMap to store the most recent index of each snowflake.
- Two variables to represent the sliding window boundaries.
- Math.max() to keep track of the largest package.
- StringBuilder to collect the results of all test cases.

The following line updates the HashMap and retrieves the previous index of the current snowflake:

```java
Integer previous = lastSeen.put(snowflake, right);
```

If the snowflake has already appeared inside the current window, the left boundary is updated:

```java
if (previous != null && previous >= left) {
    left = previous + 1;
}
```

The condition previous >= left is important because a snowflake that appeared outside the current window should not cause the window to move backward.

The maximum package size is updated using:

```java
maxLength = Math.max(maxLength, right - left + 1);
```

After processing all the snowflakes in a test case, the program outputs the maximum length.

## 4. Testing

I compiled and tested my Java implementation using the sample input provided by UVa.

### Sample Input

```text
1
5
1
2
3
2
1
```

### Expected Output

```text
3
```

### Actual Output

```text
3
```

### Testing Results

| Test | Result |
|------|--------|
| Java compilation | Passed |
| Sample input | Passed |
| Duplicate snowflake handling | Passed |
| Sliding window updates | Passed |
| Maximum package calculation | Passed |
| Matching expected output | Passed |

The program successfully compiled and produced the exact expected sample output.

The sample contains five snowflakes, and the largest possible package contains three consecutive unique snowflakes.

The two possible maximum-length sequences are:

- [1, 2, 3]
- [3, 2, 1]

Both sequences contain three unique snowflakes without any duplicates.

## 5. Comparison of the Two Solutions

| Feature | Brute Force | Sliding Window |
|---------|-------------|----------------|
| Data Structure | Array and HashSet | HashMap |
| Time Complexity | O(n²) expected on worst-case input | O(n) expected |
| Worst-Case Auxiliary Space | O(n) | O(n) |
| Processes Each Snowflake Once | No | Yes |
| Requires Input Array | Yes | No |
| Implemented | No | Yes |

For an input containing 1,000,000 unique snowflakes, the brute-force solution could examine approximately 500 billion snowflakes.

The sliding window solution would only need to process 1,000,000 snowflakes.

This demonstrates why the sliding window solution is a much better choice for large inputs.

## 6. UVa Judge Submission

The official UVa Judge submission was omitted based on the professor's clarification regarding UVa submissions.

The program was tested locally and successfully produced the expected sample output.

## Folder Structure

```text
Unique Slowflakes/
├── Solution/
│   └── Main.java
├── input.txt
└── README.md
```

## How to Compile and Run

From inside the main assignment folder, run:

```powershell
cd Solution
javac Main.java
cmd /c "java Main < ..\input.txt"
```

Expected output:

```text
3
```

## Conclusion

This exercise helped me understand how a sliding window can be used to improve the efficiency of an algorithm.

The brute-force solution would work, but it would spend too much time repeatedly examining the same snowflakes. By using a HashMap and keeping track of the most recent position of each snowflake, I was able to avoid unnecessary comparisons.

The sliding window approach reduces the expected time complexity from quadratic to linear while maintaining a worst-case auxiliary space complexity of O(n).

Overall, the sliding window solution is a better choice because it can efficiently process large amounts of data. My implementation successfully compiled and produced the correct output when tested using the official sample input.
