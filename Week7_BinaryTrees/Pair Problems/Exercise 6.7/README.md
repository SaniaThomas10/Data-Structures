
# Exercise 6.7 - Binary Tree Traversal Numbering

## Assignment Instructions

Create a subclass of BinaryTree whose nodes have fields for storing pre-order, post-order, and in-order numbers.

Write recursive methods preOrderNumber(), inOrderNumber(), and postOrderNumbers() that assign these numbers correctly.

These methods should each run in O(n) time.

## Project Overview

This Java program creates a subclass of BinaryTree called NumberedBinaryTree.

Each node contains three additional fields that store its pre-order, in-order, and post-order traversal numbers.

The program uses recursive methods to assign each node a number between 0 and n - 1 based on the order in which the nodes are visited.

## Project Structure

```text
Exercise 6.7/
├── ods/
│   ├── BinaryTree.java
│   └── NumberedBinaryTree.java
├── Main.java
└── README.md
```

## Project Files

- BinaryTree.java - Binary tree implementation reused from previous exercises.
- NumberedBinaryTree.java - Subclass containing the traversal numbering methods.
- Main.java - Tests correctness and measures execution time.
- README.md - Project documentation.

## Node Fields

| Field | Description |
| --- | --- |
| value | Identifies the node |
| preOrder | Stores the pre-order number |
| inOrder | Stores the in-order number |
| postOrder | Stores the post-order number |
| left | Reference to the left child |
| right | Reference to the right child |
| parent | Reference to the parent node |

## Pre-Order Numbering

Pre-order traversal visits the current node before visiting its children.

Traversal order: Root -> Left -> Right

### Implementation

```java
public void preOrderNumber() {
    preOrderNumber(r, 0);
}

private int preOrderNumber(Node u, int number) {

    if (u == nil)
        return number;

    u.preOrder = number++;

    number = preOrderNumber(u.left, number);
    number = preOrderNumber(u.right, number);

    return number;
}
```

## In-Order Numbering

In-order traversal visits the left subtree before visiting the current node, followed by the right subtree.

Traversal order: Left -> Root -> Right

### Implementation

```java
public void inOrderNumber() {
    inOrderNumber(r, 0);
}

private int inOrderNumber(Node u, int number) {

    if (u == nil)
        return number;

    number = inOrderNumber(u.left, number);

    u.inOrder = number++;

    number = inOrderNumber(u.right, number);

    return number;
}
```

## Post-Order Numbering

Post-order traversal visits both subtrees before visiting the current node.

Traversal order: Left -> Right -> Root

### Implementation

```java
public void postOrderNumbers() {
    postOrderNumbers(r, 0);
}

private int postOrderNumbers(Node u, int number) {

    if (u == nil)
        return number;

    number = postOrderNumbers(u.left, number);
    number = postOrderNumbers(u.right, number);

    u.postOrder = number++;

    return number;
}
```

## Figure 6.10 - Textbook Example

The program constructs the binary tree shown in Figure 6.10 of Open Data Structures.

### Pre-Order Numbering

```text
               0
           /       \
          1         6
         / \       / \
        2   3     7   9
           / \   /   / \
          4   5 8   10 11
```

### In-Order Numbering

```text
               5
           /       \
          1         8
         / \       / \
        0   3     7   10
           / \   /   /  \
          2   4 6   9   11
```

### Post-Order Numbering

```text
               11
           /        \
          4          10
         / \        /  \
        0   3      6    9
           / \    /    / \
          1   2  5    7   8
```

## Traversal Numbering Results

| Node | Pre-Order | In-Order | Post-Order |
| ---: | ---: | ---: | ---: |
| 0 | 0 | 5 | 11 |
| 1 | 1 | 1 | 4 |
| 2 | 2 | 0 | 0 |
| 3 | 3 | 3 | 3 |
| 4 | 4 | 2 | 1 |
| 5 | 5 | 4 | 2 |
| 6 | 6 | 8 | 10 |
| 7 | 7 | 7 | 6 |
| 8 | 8 | 6 | 5 |
| 9 | 9 | 10 | 9 |
| 10 | 10 | 9 | 7 |
| 11 | 11 | 11 | 8 |

All traversal numbers produced by the program match the expected numbering in Figure 6.10.

## How to Run

Open PowerShell in the Exercise 6.7 folder.

### Step 1: Compile

```powershell
javac ods/BinaryTree.java ods/NumberedBinaryTree.java Main.java
```

### Step 2: Run

```powershell
java Main
```

## Actual Output

```text
Note: ods\BinaryTree.java uses or overrides a deprecated API.
Note: Recompile with -Xlint:deprecation for details.
Exercise 6.7 - Binary Tree Traversal Numbering
=============================================

Empty tree test: Passed
Single node test: Passed

Figure 6.10 - Traversal Numbering
================================
Node     Pre-Order    In-Order     Post-Order
0        0            5            11
1        1            1            4
2        2            0            0
3        3            3            3
4        4            2            1
5        5            4            2
6        6            8            10
7        7            7            6
8        8            6            5
9        9            10           9
10       10           9            7
11       11           11           8

Figure 6.10 test: Passed

Large Tree Performance Tests
============================
N = 10,000
Pre-Order Time: 1.311600 ms
In-Order Time: 0.892100 ms
Post-Order Time: 1.242600 ms
Total Time: 3.446300 ms
Status: Passed

N = 20,000
Pre-Order Time: 0.397900 ms
In-Order Time: 0.379600 ms
Post-Order Time: 0.348300 ms
Total Time: 1.125800 ms
Status: Passed

N = 40,000
Pre-Order Time: 0.416800 ms
In-Order Time: 0.503800 ms
Post-Order Time: 0.614700 ms
Total Time: 1.535300 ms
Status: Passed

N = 80,000
Pre-Order Time: 1.129500 ms
In-Order Time: 1.377100 ms
Post-Order Time: 1.199400 ms
Total Time: 3.706000 ms
Status: Passed

N = 160,000
Pre-Order Time: 2.082200 ms
In-Order Time: 2.665800 ms
Post-Order Time: 2.746400 ms
Total Time: 7.494400 ms
Status: Passed

All 8 tests passed.
```

## Test Results

| Test Case | Result |
| --- | --- |
| Empty tree | Passed |
| Single node | Passed |
| Figure 6.10 - 12 nodes | Passed |
| Balanced tree - 10,000 nodes | Passed |
| Balanced tree - 20,000 nodes | Passed |
| Balanced tree - 40,000 nodes | Passed |
| Balanced tree - 80,000 nodes | Passed |
| Balanced tree - 160,000 nodes | Passed |

**Total Tests:** 8

**Tests Passed:** 8

**Tests Failed:** 0

**Success Rate:** 100%

The Figure 6.10 test compares every traversal number against the expected textbook numbering.

The large-tree tests verify that each traversal assigns every number from 0 to n - 1 exactly once.

## Performance Testing

The program uses System.nanoTime() to measure the execution time of each traversal numbering method.

Tree construction and result verification are performed outside the timed section.

| N | Pre-Order (ms) | In-Order (ms) | Post-Order (ms) | Total (ms) |
| ---: | ---: | ---: | ---: | ---: |
| 10,000 | 1.311600 | 0.892100 | 1.242600 | 3.446300 |
| 20,000 | 0.397900 | 0.379600 | 0.348300 | 1.125800 |
| 40,000 | 0.416800 | 0.503800 | 0.614700 | 1.535300 |
| 80,000 | 1.129500 | 1.377100 | 1.199400 | 3.706000 |
| 160,000 | 2.082200 | 2.665800 | 2.746400 | 7.494400 |

## Results Analysis

After compiling and running my program, all eight test cases passed successfully.

The program correctly assigned pre-order, in-order, and post-order numbers to every node in the binary tree from Figure 6.10.

I also tested larger balanced binary trees containing 10,000, 20,000, 40,000, 80,000, and 160,000 nodes.

The largest tree contained 160,000 nodes, and all three traversal numbering methods were completed in a combined time of 7.494400 milliseconds.

When the number of nodes increased from 80,000 to 160,000, the total execution time increased from 3.706000 milliseconds to 7.494400 milliseconds. This is approximately twice the execution time for twice the number of nodes, which is consistent with linear time complexity.

However, the execution time for 10,000 nodes was greater than the execution time for 20,000 nodes. This could be caused by Java Virtual Machine warm-up, runtime optimization, or other system activity.

The exact cause cannot be determined from a single execution.

Although the timing results are consistent with linear growth for the larger trees, the mathematical analysis of the algorithms provides the justification for their O(n) time complexity.

The compiler also displayed a deprecation warning because the BinaryTree implementation uses an older Java API. This warning did not prevent the program from compiling or running successfully.

## Complexity Analysis

| Method | Time Complexity | Auxiliary Space |
| --- | --- | --- |
| preOrderNumber() | O(n) | O(h + 1) |
| inOrderNumber() | O(n) | O(h + 1) |
| postOrderNumbers() | O(n) | O(h + 1) |
| All three methods | O(n) | O(h + 1) |

Where:

- n is the number of nodes in the binary tree.
- h is the height of the binary tree.

## Complexity Justification

Each of my traversal numbering methods has a time complexity of O(n) because every node in the binary tree is visited exactly once during each traversal.

At each node, the method assigns a number and increases the counter, which takes constant time.

The recursive calls also check for empty subtrees, but the total number of these calls is proportional to the number of nodes.

Although the three methods visit nodes in different orders, they all perform a constant amount of work per node.

Running all three methods requires three separate traversals.

O(n) + O(n) + O(n) = O(3n) = O(n)

Therefore, each individual traversal and all three traversals combined have linear time complexity.

More precisely, each traversal has Theta(n) running time because every node must receive a traversal number.

The auxiliary space complexity is O(h + 1) because the methods use recursion.

For a balanced binary tree, the auxiliary space complexity is O(log n). In the worst case, a skewed binary tree can require O(n) auxiliary space.

The three additional numbering fields require constant storage per node, resulting in O(n) total additional storage across all nodes.

## Data Structures and Concepts Used

- Binary Trees
- Nodes
- Subtrees
- Pre-Order Traversal
- In-Order Traversal
- Post-Order Traversal
- Depth-First Search
- Recursion
- Inheritance
- Subclasses
- Generic Classes
- Parent Pointers
- Time Complexity
- Space Complexity
- Execution Time Measurement

## Implementation Notes

- NumberedBinaryTree extends BinaryTree.
- The Node class extends BinaryTree.BTNode.
- Each node stores three traversal numbers.
- Each traversal begins numbering at zero.
- All three numbering methods use recursion.
- The numbering counter is passed through recursive calls.
- Numbering does not modify the structure of the tree.
- Figure 6.10 is used to verify the correct traversal order.
- Large balanced trees contain up to 160,000 nodes.
- All eight test cases passed successfully.
- Extremely deep trees may exceed Java's recursive call stack.
- The BinaryTree implementation produces a deprecation warning.
- Actual execution times may vary depending on JVM optimization and system performance.
- Additional timing trials would provide more reliable performance measurements.
- The large-tree tests verify numbering uniqueness and range, while the Figure 6.10 test verifies the exact traversal order.

## Conclusion

The purpose of this exercise was to create a subclass of BinaryTree that assigns pre-order, in-order, and post-order numbers to its nodes.

I accomplished this by implementing three recursive methods that visit the nodes in the appropriate order and assign a unique traversal number.

After testing my implementation on eight different test cases, including trees containing up to 160,000 nodes, all tests passed successfully.

The traversal numbers generated for Figure 6.10 also matched the textbook illustration.

By visiting every node exactly once during each traversal, all three methods achieve the required O(n) time complexity.

## Course Information

- Course: Data Structures
- Week: Week 7
- Chapter: Chapter 6 - Binary Trees
- Assignment: Exercise 6.7
- Programming Language: Java
- Textbook: Open Data Structures (Java)

## Reference

[Open Data Structures - Chapter 6: Discussion and Exercises](https://opendatastructures.org/ods-java/6_3_Discussion_Exercises.html)
