# Graphs Utility Collection for Java Competitive Programming

This repository contains commonly used **Graph traversal algorithms** implemented in Java for solving Competitive Programming and graph-based problems.

The folder includes:

- Breadth First Search (BFS)
- Depth First Search (DFS)

---

# 📂 Files Included

| File | Description |
|------|-------------|
| `BFS.java` | Breadth First Search traversal implementation |
| `DFS.java` | Depth First Search traversal implementation |

---

# 1. Breadth First Search (BFS)

BFS is a graph traversal algorithm that explores nodes level by level.

It uses:

```
Queue Data Structure
```

BFS starts from a source node and visits all reachable nodes by exploring nearby vertices first.

---

## BFS Algorithm Steps

1. Add the starting node into the queue.
2. Mark the node as visited.
3. Remove a node from the queue.
4. Visit all unvisited adjacent nodes.
5. Add them to the queue.
6. Repeat until the queue becomes empty.

---

## BFS Example

Graph:

```
0 ---- 1 ---- 3
|
2
```

Starting Node:

```
0
```

Traversal:

```
0 1 2 3
```

---

## BFS Function

```java
bfs(graph, source)
```

---

## BFS Applications

Used in:

- Shortest path in an unweighted graph
- Level order traversal
- Finding connected components
- Finding minimum steps problems
- Bipartite graph checking
- Network broadcasting problems

---

# 2. Depth First Search (DFS)

DFS is a graph traversal algorithm that explores as deep as possible before backtracking.

It uses:

```
Recursion / Stack Data Structure
```

DFS starts from a source node and continues visiting adjacent nodes until no unvisited node remains.

---

## DFS Algorithm Steps

1. Start from the source node.
2. Mark the node as visited.
3. Visit an unvisited adjacent node.
4. Repeat recursively.
5. Backtrack when no nodes are left.

---

## DFS Example

Graph:

```
0 ---- 1 ---- 3
|
2
```

Starting Node:

```
0
```

Possible Traversal:

```
0 1 3 2
```

---

## DFS Function

```java
dfs(graph, source)
```

---

## DFS Applications

Used in:

- Detecting cycles in graphs
- Topological sorting
- Connected components
- Path finding
- Maze problems
- Strongly connected components
- Backtracking problems

---

# BFS vs DFS

| BFS | DFS |
|-----|-----|
| Uses Queue | Uses Stack/Recursion |
| Traverses level by level | Goes deep first |
| Finds shortest path in unweighted graph | Useful for path exploration |
| Requires more memory for wide graphs | Requires more memory for deep graphs |

---

# Graph Representation

## Adjacency List

Example:

```java
ArrayList<Integer>[] graph;
```

Stores all connected vertices of each node.

Example:

```
0 -> 1,2
1 -> 0,3
2 -> 0
3 -> 1
```

---

# Example Usage

```java
ArrayList<Integer>[] graph = new ArrayList[n];

for(int i = 0; i < n; i++)
    graph[i] = new ArrayList<>();

BFS.bfs(graph, 0);

DFS.dfs(graph, 0);
```

---

# Applications in Competitive Programming

These graph utilities are useful for:

- Graph Traversal Problems
- Connected Components
- Shortest Path Problems
- Cycle Detection
- Tree Problems
- Grid Traversal
- Topological Sorting
- Dynamic Programming on Graphs

---

# Author

Java Competitive Programming Graph Template
