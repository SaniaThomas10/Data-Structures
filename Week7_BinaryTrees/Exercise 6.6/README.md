
# Exercise 6.6 - Size-Balanced Binary Tree

## Assignment Instructions

A binary tree is size-balanced if, for every node u, the size of the subtrees rooted at u.left and u.right differ by at most one.

Write a recursive method, isBalanced(), that tests if a binary tree is balanced. Your method should run in O(n) time.

Be sure to test your code on some large trees with different shapes; it is easy to write a method that takes much longer than O(n) time.

## Project Overview

This Java program implements a recursive method that determines whether a binary tree is size-balanced.

A binary tree is size-balanced when the number of nodes in the left and right subtrees of every node differs by at most one.

The implementation uses a post-order traversal to calculate subtree sizes and check whether each subtree is balanced during the same traversal.

This prevents the program from repeatedly calculating the sizes of the same subtrees.

## Project Structure

```text
Exercise 6.6/
├── ods/
│   └── BinaryTree.java
├── Main.java
└── README.md
```

## Project Files

- `BinaryTree.java` - Contains the binary tree implementation and the new isBalanced() method.
- `Main.java` - Creates and tests binary trees with different sizes and shapes.
- `README.md` - Project documentation.

## Implementation

```java
public boolean isBalanced() {
    return balancedSize(r) != -1;
}

private int balancedSize(Node u) {

    if (u == nil)
        return 0;

    int leftSize = balancedSize(u.left);

    if (leftSize == -1)
        return -1;

    int rightSize = balancedSize(u.right);

    if (rightSize == -1)
        return -1;

    if (Math.abs(leftSize - rightSize) > 1)
        return -1;

    return 1 + leftSize + rightSize;
}
```

## How It Works

1. Start at the root of the binary tree.
2. If the current node is nil, return 0.
3. Recursively calculate the size of the left subtree.
4. If the left subtree is unbalanced, return -1.
5. Recursively calculate the size of the right subtree.
6. If the right subtree is unbalanced, return -1.
7. Compare the sizes of the left and right subtrees.
8. If their sizes differ by more than one, return -1.
9. Otherwise, return the combined subtree size plus one.
10. The isBalanced() method returns true if the helper method does not return -1.

## Balanced Tree Example

```text
        4
       / \
      2   6
     / \ / \
    1  3 5  7
```

The left subtree contains three nodes, and the right subtree contains three nodes.

Every node satisfies the size-balance condition.

Expected result: true

## Unbalanced Tree Example

```text
        4
       /
      3
     /
    2
   /
  1
```

The left subtree of the root contains three nodes, while the right subtree contains zero nodes.

The difference is greater than one.

Expected result: false

## Figure 6.10 - Textbook Example

The following tree uses the pre-order numbering shown in Figure 6.10 of Open Data Structures.

```text
             0
           /   \
          1     6
         / \   / \
        2   3 7   9
           / \/   / \
          4  5 8 10 11
```

The tree contains 12 nodes.

### Subtree Size Analysis

| Node | Left Subtree Size | Right Subtree Size | Difference |
| ---: | ---: | ---: | ---: |
| 0 | 5 | 6 | 1 |
| 1 | 1 | 3 | 2 |
| 3 | 1 | 1 | 0 |
| 6 | 2 | 3 | 1 |
| 7 | 1 | 0 | 1 |
| 9 | 1 | 1 | 0 |

All remaining nodes are leaves with subtree sizes of zero.

Although the root satisfies the size-balance condition, node 1 does not. Its left subtree contains one node, while its right subtree contains three nodes.

The difference is two, meaning the entire binary tree is not size-balanced.

Expected result: false

Actual result: false

This example demonstrates why the program must check the balance condition throughout the tree instead of only checking the root.

## Tree Traversal Methods

Figure 6.10 also demonstrates three different binary tree traversal methods.

### Pre-Order Traversal

Visits the root before visiting its children.

Order: Root -> Left -> Right

### In-Order Traversal

Visits the left subtree, followed by the root, and then the right subtree.

Order: Left -> Root -> Right

### Post-Order Traversal

Visits both subtrees before processing the root.

Order: Left -> Right -> Root

The isBalanced() implementation uses a post-order approach because the sizes of both subtrees must be determined before checking the current node.

## How to Run

Open PowerShell in the Exercise 6.6 folder.

### Step 1: Compile the Java Files

```powershell
javac ods/BinaryTree.java Main.java
```

### Step 2: Run the Program

```powershell
java Main
```

## Actual Output

```text
Note: ods\BinaryTree.java uses or overrides a deprecated API.
Note: Recompile with -Xlint:deprecation for details.
Exercise 6.6 - Size-Balanced Binary Tree
========================================

Empty tree
Expected: true
Result: true
Time: 0.007900 ms
Status: Passed

Single node
Expected: true
Result: true
Time: 0.072400 ms
Status: Passed

Balanced tree - 7 nodes
Expected: true
Result: true
Time: 0.004700 ms
Status: Passed

Balanced tree - 10 nodes
Expected: true
Result: true
Time: 0.006200 ms
Status: Passed

Left-skewed tree - 10 nodes
Expected: false
Result: false
Time: 0.004800 ms
Status: Passed

Right-skewed tree - 10 nodes
Expected: false
Result: false
Time: 0.006000 ms
Status: Passed

Balanced root with unbalanced subtree
Expected: false
Result: false
Time: 0.003900 ms
Status: Passed

Large balanced tree - 10000 nodes
Expected: true
Result: true
Time: 0.646800 ms
Status: Passed

Large balanced tree - 20000 nodes
Expected: true
Result: true
Time: 0.531900 ms
Status: Passed

Large balanced tree - 40000 nodes
Expected: true
Result: true
Time: 1.540100 ms
Status: Passed

Large balanced tree - 80000 nodes
Expected: true
Result: true
Time: 4.446800 ms
Status: Passed

Large balanced tree - 160000 nodes
Expected: true
Result: true
Time: 1.486800 ms
Status: Passed

Left-skewed tree - 1000 nodes
Expected: false
Result: false
Time: 69.572000 ms
Status: Passed

Right-skewed tree - 1000 nodes
Expected: false
Result: false
Time: 1.153900 ms
Status: Passed

Unbalanced tree - 120001 nodes
Expected: false
Result: false
Time: 5.754200 ms
Status: Passed

Figure 6.10 - 12 nodes
Expected: false
Result: false
Time: 0.018600 ms
Status: Passed

All 16 tests passed.
```

## Test Results

| Test Case | Expected | Actual | Time (ms) | Status |
| --- | --- | --- | ---: | --- |
| Empty tree | true | true | 0.007900 | Passed |
| Single node | true | true | 0.072400 | Passed |
| Balanced - 7 nodes | true | true | 0.004700 | Passed |
| Balanced - 10 nodes | true | true | 0.006200 | Passed |
| Left-skewed - 10 nodes | false | false | 0.004800 | Passed |
| Right-skewed - 10 nodes | false | false | 0.006000 | Passed |
| Balanced root with unbalanced subtree | false | false | 0.003900 | Passed |
| Balanced - 10,000 nodes | true | true | 0.646800 | Passed |
| Balanced - 20,000 nodes | true | true | 0.531900 | Passed |
| Balanced - 40,000 nodes | true | true | 1.540100 | Passed |
| Balanced - 80,000 nodes | true | true | 4.446800 | Passed |
| Balanced - 160,000 nodes | true | true | 1.486800 | Passed |
| Left-skewed - 1,000 nodes | false | false | 69.572000 | Passed |
| Right-skewed - 1,000 nodes | false | false | 1.153900 | Passed |
| Unbalanced - 120,001 nodes | false | false | 5.754200 | Passed |
| Figure 6.10 - 12 nodes | false | false | 0.018600 | Passed |

**Total Tests:** 16

**Tests Passed:** 16

**Tests Failed:** 0

**Success Rate:** 100%

## Performance Testing

The program uses System.nanoTime() to measure the execution time of the isBalanced() method.

Tree construction is performed before the timer starts, meaning the recorded times measure the balance-checking operation rather than the time required to create each tree.

### Large Balanced Trees

| Number of Nodes | Execution Time (ms) | Result |
| ---: | ---: | --- |
| 10,000 | 0.646800 | true |
| 20,000 | 0.531900 | true |
| 40,000 | 1.540100 | true |
| 80,000 | 4.446800 | true |
| 160,000 | 1.486800 | true |

### Large Unbalanced Trees

| Tree Shape | Number of Nodes | Execution Time (ms) | Result |
| --- | ---: | ---: | --- |
| Left-skewed | 1,000 | 69.572000 | false |
| Right-skewed | 1,000 | 1.153900 | false |
| Unequal subtree sizes | 120,001 | 5.754200 | false |

## Results Analysis

After compiling and running my program, all 16 test cases passed successfully. The isBalanced() method returned the expected result for every tree that was tested.

I tested several different tree shapes, including empty trees, single nodes, balanced trees, left-skewed trees, right-skewed trees, and trees that were balanced at the root but contained an unbalanced subtree.

The largest balanced tree contained 160,000 nodes and was successfully checked in 1.486800 milliseconds.

I also tested a large unbalanced tree containing 120,001 nodes. The program correctly identified it as unbalanced in 5.754200 milliseconds.

The execution times did not consistently increase as the number of nodes increased. For example, the balanced tree containing 160,000 nodes was checked faster than the tree containing 80,000 nodes.

The left-skewed tree containing 1,000 nodes also took significantly longer than the right-skewed tree of the same size.

These differences could be caused by JVM optimization, garbage collection, system activity, recursion overhead, or differences in how the algorithm processes each tree shape. The exact cause cannot be determined from a single execution.

The timing results alone do not prove linear time complexity. However, the algorithm achieves O(n) worst-case time complexity because each node is visited at most once.

The compiler displayed a deprecation warning because the original textbook implementation uses an older Java API. This warning did not affect the execution of the program or the test results.

## Complexity Analysis

| Complexity | Result |
| --- | --- |
| Worst-Case Time Complexity | O(n) |
| Auxiliary Space Complexity | O(h + 1) |
| Balanced Tree Auxiliary Space | O(log n) |
| Worst-Case Auxiliary Space | O(n) |

Where:

- n is the number of nodes in the binary tree.
- h is the height of the binary tree.

## Complexity Justification

The time complexity of my isBalanced() method is O(n) because every node in the binary tree is visited at most once.

The recursive helper method calculates the sizes of the left and right subtrees while also checking whether each subtree is balanced.

Instead of repeatedly calling the original size() method, my implementation calculates subtree sizes and checks balance during the same traversal.

Each node performs a constant amount of additional work, including comparing the subtree sizes and returning the combined size.

If an unbalanced subtree is found, the method returns -1 without performing unnecessary additional traversal.

A completely size-balanced tree requires every node to be visited. Therefore, the worst-case running time is Theta(n), which satisfies the required O(n) time complexity.

The auxiliary space complexity is O(h + 1) because the recursive calls are stored on the Java call stack.

For a balanced binary tree, the height is O(log n), resulting in O(log n) auxiliary space.

For a deeply skewed binary tree, the height can be O(n), resulting in O(n) auxiliary space.

## Why Not Use size() Repeatedly?

An inefficient implementation might calculate the size of both subtrees separately at every node.

```java
boolean isBalanced(Node u) {

    if (u == nil)
        return true;

    if (Math.abs(size(u.left) - size(u.right)) > 1)
        return false;

    return isBalanced(u.left)
        && isBalanced(u.right);
}
```

This implementation repeatedly visits the same nodes when calculating subtree sizes.

Even for a balanced binary tree, this approach takes Theta(n log n) time because subtree sizes are recalculated at each level.

My implementation avoids this problem by calculating subtree sizes and checking balance in a single post-order traversal.

## Data Structures and Concepts Used

- Binary Trees
- Subtrees
- Size-Balanced Binary Trees
- Recursive Methods
- Post-Order Traversal
- Pre-Order Traversal
- In-Order Traversal
- Depth-First Search
- Parent Pointers
- Generic Classes
- Inheritance
- Time Complexity
- Space Complexity
- Execution Time Measurement

## Implementation Notes

- The BinaryTree implementation from Exercise 6.4 is reused.
- The isBalanced() method uses recursion.
- The balancedSize() helper method returns -1 when an unbalanced subtree is found.
- An empty binary tree is considered balanced.
- A single-node binary tree is considered balanced.
- The method checks subtree sizes rather than subtree heights.
- The method does not modify the binary tree.
- Figure 6.10 is included as an additional test case.
- Large balanced trees contain up to 160,000 nodes.
- Skewed trees are limited to 1,000 nodes to reduce the risk of a Java stack overflow.
- All 16 test cases passed successfully.
- The textbook implementation produces a Java deprecation warning.
- Execution times may vary depending on JVM optimization and system performance.
- Additional repeated timing trials would provide more reliable performance measurements.

## Conclusion

The purpose of this exercise was to implement an efficient recursive method that determines whether a binary tree is size-balanced.

I accomplished this by using a post-order traversal to calculate subtree sizes and check the balance condition at each node.

After testing my implementation on 16 different binary trees, including trees with up to 160,000 nodes, all test cases returned the expected results.

By combining subtree size calculations and balance checking into a single traversal, the method avoids repeatedly visiting the same nodes and achieves the required O(n) worst-case time complexity.

## Course Information

- **Course:** Data Structures
- **Week:** Week 7
- **Chapter:** Chapter 6 - Binary Trees
- **Assignment:** Exercise 6.6
- **Programming Language:** Java
- **Textbook:** Open Data Structures (Java)

## Reference

[Open Data Structures - Chapter 6: Discussion and Exercises](https://opendatastructures.org/ods-java/6_3_Discussion_Exercises.html)
