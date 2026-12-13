
# Exercise 6.4 - Non-Recursive Subtree Size

## Assignment Instructions

Implement a non-recursive method, size2(u), that computes the size of the subtree rooted at node u.

## Project Overview

This Java program implements a non-recursive method for calculating the number of nodes in a subtree of a binary tree.

The original BinaryTree implementation from Open Data Structures is used as the starting point. The new size2(Node u) method uses a stack instead of recursion to traverse the subtree and count its nodes.

## Project Structure

```text
Exercise 6.4/
├── ods/
│   └── BinaryTree.java
├── Main.java
└── README.md
```

## Project Files

- `BinaryTree.java` - Contains the binary tree implementation and the new non-recursive size2(u) method.
- `Main.java` - Creates a binary tree and compares the recursive and non-recursive methods.
- `README.md` - Project documentation.

## Binary Tree Example

The following binary tree is used to test the implementation:

```text
        8
       / \
      4   12
     / \    \
    2   6    14
```

The entire tree contains six nodes. The subtree rooted at node 4 contains three nodes, and the subtree rooted at node 12 contains two nodes.

## Implementation

```java
public int size2(Node u) {
    if (u == nil)
        return 0;

    Stack<Node> stack = new Stack<>();
    stack.push(u);

    int count = 0;

    while (!stack.isEmpty()) {
        Node current = stack.pop();
        count++;

        if (current.left != nil)
            stack.push(current.left);

        if (current.right != nil)
            stack.push(current.right);
    }

    return count;
}
```

## How It Works

1. Check whether the starting node is nil.
2. If the node is nil, return 0.
3. Create a stack to store nodes.
4. Push the starting node onto the stack.
5. Remove a node from the stack.
6. Increase the counter by one.
7. Push its left and right children onto the stack if they exist.
8. Repeat until the stack is empty.
9. Return the total number of nodes visited.

The method uses depth-first traversal to visit every node in the subtree without making recursive calls.

## Recursive vs. Non-Recursive Implementation

### Original Recursive Method

```java
protected int size(Node u) {
    if (u == nil)
        return 0;

    return 1 + size(u.left) + size(u.right);
}
```

The recursive method calculates the subtree size by recursively visiting the left and right children.

The non-recursive method performs the same task using an explicit stack instead of relying on the Java call stack.

## How to Run

Open PowerShell in the project folder.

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
Empty tree: recursive = 0, non-recursive = 0
Single node: recursive = 1, non-recursive = 1
Full tree: recursive = 6, non-recursive = 6
Left subtree: recursive = 3, non-recursive = 3
Right subtree: recursive = 2, non-recursive = 2
Leaf: recursive = 1, non-recursive = 1
All tests passed.
```

## Test Results

| Test Case | Recursive | Non-Recursive | Status |
| --- | ---: | ---: | --- |
| Empty tree | 0 | 0 | Passed |
| Single node | 1 | 1 | Passed |
| Full tree | 6 | 6 | Passed |
| Left subtree | 3 | 3 | Passed |
| Right subtree | 2 | 2 | Passed |
| Leaf | 1 | 1 | Passed |

**Total Tests:** 6

**Tests Passed:** 6

**Tests Failed:** 0

## Results Analysis

After compiling and running my program, all six test cases passed successfully. The non-recursive size2(u) method returned the same results as the original recursive size(u) method for every test case.

I tested an empty tree, a single node, the entire tree, two different subtrees, and a leaf node. Each test returned the correct number of nodes.

These results demonstrate that my implementation correctly calculates subtree sizes for the tested cases without using recursion.

The compiler displayed a deprecation warning because the original textbook implementation uses an older Java API. However, this warning did not affect the execution of the program or the test results.

## Complexity Analysis

| Complexity | Recursive | Non-Recursive |
| --- | --- | --- |
| Time Complexity | O(n) | O(n) |
| Auxiliary Space Complexity | O(h + 1) | O(h + 1) |
| Worst-Case Auxiliary Space | O(n) | O(n) |

Where:

- n is the number of nodes in the subtree.
- h is the height of the subtree.

## Complexity Justification

The time complexity of the size2(u) method is O(n) because every node in the subtree is visited exactly once. Each node is pushed onto the stack and removed from the stack one time, and the counter is increased once for every node.

The auxiliary space complexity is O(h + 1) because the stack stores nodes that still need to be visited. For a balanced binary tree, this requires at most O(log n) additional space. In the worst case, the stack can require O(n) additional space.

Both the recursive and non-recursive methods have the same time complexity. The main difference is that the recursive method uses the Java call stack, while the non-recursive method uses an explicit stack.

Another possible implementation could use parent pointers to traverse the subtree with O(1) auxiliary space.

## Data Structures and Concepts Used

- Binary Trees
- Subtrees
- Nodes
- Stacks
- Depth-First Search
- Recursive Traversal
- Non-Recursive Traversal
- Parent Pointers
- Generic Classes
- Inheritance
- Time Complexity
- Space Complexity

## Implementation Notes

- The original binary tree implementation is used as the foundation.
- The new size2(Node u) method does not use recursion.
- The method supports empty subtrees.
- The method can calculate the size of any subtree.
- The method does not modify the binary tree.
- All six test cases passed successfully.
- The Java deprecation warning does not prevent the program from running.
- An explicit stack was chosen for this implementation.

## Conclusion

The purpose of this exercise was to implement a non-recursive method that calculates the size of a subtree. I accomplished this by using a stack to traverse the subtree and count each node.

After testing the implementation, I found that the non-recursive method returned the same results as the original recursive method for all six test cases.

Both implementations have a time complexity of O(n), but they use different approaches to traversal. This exercise demonstrates how a recursive algorithm can be converted into a non-recursive algorithm using a stack.

## Course Information

- **Course:** Data Structures
- **Chapter:** Chapter 6 - Binary Trees
- **Assignment:** Exercise 6.4
- **Programming Language:** Java
- **Textbook:** Open Data Structures (Java)

## Reference

[Open Data Structures - Chapter 6: Binary Trees](https://opendatastructures.org/ods-java/6_Binary_Trees.html)
