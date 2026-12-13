
# UVa 11906 - Knight in War Grid

## Problem

The goal of this problem is to determine how many reachable squares on a grid have an even or odd number of valid knight movements.

The knight starts at position (0, 0) and moves according to the given values M and N.

The knight cannot land on squares containing water or move outside the grid.

For each reachable square, the program must count the number of distinct valid neighboring squares and classify it as either even or odd.

## Solution

For this problem, I used Breadth-First Search (BFS) to explore all reachable squares starting from position (0, 0).

I treated the grid as an undirected graph where each square represents a vertex and each valid knight movement represents an edge.

Instead of creating an adjacency list for the entire graph, I generated the neighboring vertices using the possible knight movements.

I used a visited array to ensure that each reachable square was processed only once.

For every visited square, I counted all valid neighboring squares, including those that had already been visited.

If the number of valid movements was even, I increased the even counter. Otherwise, I increased the odd counter.

## Handling Special Cases

One of the most important parts of this problem is avoiding duplicate knight movements.

Normally, a knight has eight possible movement combinations:

    (M, N)
    (M, -N)
    (-M, N)
    (-M, -N)
    (N, M)
    (N, -M)
    (-N, M)
    (-N, -M)

However, some of these movements become duplicates when:

- M = 0
- N = 0
- M = N

In these situations, there are only four distinct movement combinations instead of eight.

To solve this problem, I used a HashSet to store unique movement combinations before performing BFS.

This prevents the same neighboring square from being counted multiple times.

## Algorithm

1. Read the number of test cases.
2. Read the grid dimensions and movement values.
3. Initialize the water and visited arrays.
4. Mark all squares containing water.
5. Generate the possible knight movements.
6. Remove duplicate movements using a HashSet.
7. Start BFS from position (0, 0).
8. Count the valid neighboring squares for each reachable square.
9. Classify each square as even or odd.
10. Print the results for each test case.

## Why the Algorithm Works

BFS visits every square that can be reached from the starting position.

The visited array prevents the same square from being processed more than once.

The HashSet ensures that each possible movement is unique.

Since knight movements are reversible, the number of valid outgoing movements is equal to the number of squares from which the knight can reach the current square.

By counting all distinct valid neighboring squares, the algorithm correctly determines whether each reachable square has an even or odd degree.

Squares that cannot be reached from (0, 0) are never processed or counted.

## Complexity Analysis

Let:

- R = number of rows
- C = number of columns
- W = number of water squares
- V = number of vertices
- E = number of edges

The maximum number of vertices is R * C.

Each vertex has at most eight distinct neighboring vertices.

Therefore, the number of undirected edges is at most 4 * R * C.

Breadth-First Search has a time complexity of O(V + E).

Substituting the maximum number of vertices and edges gives:

    O(R * C + 4 * R * C)

    = O(R * C)

Generating the knight movements requires O(1) time because there are only eight possible movement combinations.

Marking the water squares requires O(W) time. Since W cannot exceed R * C, this does not change the overall complexity.

### Space Complexity

The water array requires O(R * C) space.

The visited array requires O(R * C) space.

The BFS queue requires at most O(R * C) space.

The movement list and HashSet require O(1) space because they contain at most eight movements.

Therefore, the total space complexity is O(R * C).

| Operation | Complexity |
|-----------|------------|
| Initialize arrays | O(R * C) |
| Mark water squares | O(W) |
| Generate unique movements | O(1) |
| Breadth-First Search | O(R * C) |
| Total time complexity | O(R * C) |
| Total space complexity | O(R * C) |

## Maximum Input Analysis

The maximum grid size is 100 by 100.

This means that the maximum number of squares is:

    100 * 100 = 10,000

Since each square has at most eight possible movements, the algorithm performs at most:

    10,000 * 8 = 80,000

movement checks per test case.

With a maximum of 50 test cases, the algorithm performs at most 4,000,000 movement checks.

This makes BFS an efficient solution for the given input constraints.

## Testing

I selected four special test cases to check the situations where duplicate movements could occur.

These tests cover:

- M = 0
- N = 0
- M = N
- A knight that cannot move from its starting position

### Input (input.txt)

```text
4
3 3 0 1
0
3 3 1 0
0
3 3 1 1
0
3 3 2 1
2
1 2
2 1
```

### Expected Output

```text
Case 1: 5 4
Case 2: 5 4
Case 3: 1 4
Case 4: 1 0
```

### Test Case Analysis

| Case | M | N | Even | Odd | Purpose |
|------|---|---|------|-----|---------|
| 1 | 0 | 1 | 5 | 4 | Tests duplicate movements when M = 0 |
| 2 | 1 | 0 | 5 | 4 | Tests duplicate movements when N = 0 |
| 3 | 1 | 1 | 1 | 4 | Tests duplicate movements when M = N |
| 4 | 2 | 1 | 1 | 0 | Tests an isolated starting square |

### Case 1: M = 0

The knight can move horizontally or vertically by one square.

All nine squares are reachable.

The four corner squares and the center square have an even number of valid movements. The remaining four squares have an odd number of valid movements.

Expected result: 5 even and 4 odd.

### Case 2: N = 0

This case produces the same distinct movements as Case 1.

Expected result: 5 even and 4 odd.

### Case 3: M = N

The knight can only move diagonally.

Starting from (0, 0), the knight can reach the four corners and the center square.

The center has four valid movements, while each corner has one valid movement.

Expected result: 1 even and 4 odd.

### Case 4: Isolated Starting Square

Both possible destinations from position (0, 0) contain water.

The knight cannot move to another square.

Since zero is an even number, the starting square is classified as even.

Expected result: 1 even and 0 odd.

## Official Sample Output

The original UVa problem also provides the following sample output:

```text
Case 1: 8 0
Case 2: 4 10
```

However, I chose to use the special test cases in my input.txt file to focus on the edge cases mentioned in the assignment.

## Folder Structure

```text
Knight in War Grid/
├── Solution/
│   └── Main.java
├── input.txt
└── README.md
```

## How to Compile and Run

From the Knight in War Grid directory, run:

```powershell
cd Solution
javac Main.java
cmd /c "java Main < ..\input.txt"
```

## UVa Judge

Submitting the solution to the UVa judge was not required, according to the professor's instructions.

## Conclusion

For this problem, I implemented a Breadth-First Search algorithm to explore all reachable squares and determine whether each square has an even or odd number of valid knight movements.

Using a HashSet allowed me to handle duplicate movements when M = 0, N = 0, or M = N.

The algorithm achieves O(R * C) time complexity and O(R * C) space complexity, making it efficient for the maximum input size.
