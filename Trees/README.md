# Trees Utility Collection for Java Competitive Programming

This repository contains commonly used **Tree algorithms and utilities** implemented in Java for solving Competitive Programming and Interview problems.

The folder includes:

- Binary Tree Traversals
- Binary Search Tree Operations
- Tree Properties
- Common Tree Problems

---

# 📂 Files Included

| File | Description |
|------|-------------|
| `TreeTemplate.java` | Contains common Binary Tree and BST operations |

---

# Tree Node Structure

A Binary Tree node contains:

```java
class TreeNode {

    int val;
    TreeNode left;
    TreeNode right;
}
```

Each node stores:

- Value
- Reference to left child
- Reference to right child

---

# 1. Tree Traversals

Tree traversal means visiting all nodes of a tree.

---

## Preorder Traversal

Order:

```
Root → Left → Right
```

Function:

```java
preorder(root)
```

Example:

```
Tree:

        1
       / \
      2   3


Output:

1 2 3
```

Applications:

- Creating tree copy
- Expression trees

---

## Inorder Traversal

Order:

```
Left → Root → Right
```

Function:

```java
inorder(root)
```

Applications:

- Gives sorted order in Binary Search Tree

Example:

```
BST:

       2
      / \
     1   3


Output:

1 2 3
```

---

## Postorder Traversal

Order:

```
Left → Right → Root
```

Function:

```java
postorder(root)
```

Applications:

- Deleting a tree
- Bottom-up tree processing

---

## Level Order Traversal

Uses:

```
Queue
```

Visits nodes level by level.

Function:

```java
levelOrder(root)
```

Applications:

- BFS in trees
- Level based problems

---

# 2. Tree Properties

## Height of Binary Tree

Function:

```java
height(root)
```

Returns the maximum depth of the tree.

Example:

```
        1
       /
      2
     /
    3

Height = 3
```

---

## Count Nodes

Function:

```java
countNodes(root)
```

Returns total number of nodes present in the tree.

---

# 3. Searching in Binary Tree

Function:

```java
search(root,value)
```

Checks whether a value exists in the tree.

Example:

```
Search 5

Output:
true
```

---

# 4. Diameter of Binary Tree

Diameter represents the longest path between any two nodes.

Function:

```java
diameter(root)
```

Applications:

- Tree path problems
- Tree DP problems

---

# 5. Lowest Common Ancestor (LCA)

Finds the lowest node that has two given nodes as descendants.

Function:

```java
LCA(root,node1,node2)
```

Applications:

- Distance between nodes
- Tree queries
- Binary tree problems

---

# 6. Binary Search Tree (BST)

A BST follows:

```
Left subtree < Root < Right subtree
```

---

## Insert Node

Function:

```java
insert(root,value)
```

Adds a new node while maintaining BST properties.

---

## Search in BST

Function:

```java
bstSearch(root,value)
```

Searches efficiently using BST properties.

---

# Applications

Tree utilities are useful for:

- Binary Tree Problems
- Binary Search Trees
- Recursive Problems
- Tree DP
- Lowest Common Ancestor
- Diameter Problems
- Path Sum Problems
- Competitive Programming

---

# Example Usage

```java
TreeNode root = new TreeNode(1);

root.left = new TreeNode(2);

root.right = new TreeNode(3);


preorder(root);

inorder(root);

postorder(root);

levelOrder(root);
```

---

# Common Competitive Programming Topics

This template helps in solving:

- Tree Traversals
- Height and Depth Problems
- Path Problems
- Subtree Problems
- BST Problems
- Tree Dynamic Programming
- Graph Representation of Trees

---

# Author

Java Competitive Programming Tree Template
