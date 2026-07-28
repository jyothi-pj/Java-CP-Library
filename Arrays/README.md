# Arrays Utility Collection for Java Competitive Programming

This repository contains commonly used **Array and Data Structure utilities** for solving Competitive Programming problems faster using Java.

The folder includes implementations of:

- Binary Search utilities
- Disjoint Set Union (DSU)
- Prefix and Suffix Sum
- Sliding Window techniques

---

# 📂 Files Included

| File | Description |
|------|-------------|
| `BinarySearch.java` | Lower Bound and Upper Bound implementation |
| `DSU.java` | Union Find data structure with Path Compression and Union by Size |
| `PrefixSum.java` | Prefix Sum and Suffix Sum utilities |
| `SlidingWindow.java` | Common Sliding Window problems |

---

# 1. Binary Search Utility

## Lower Bound

Finds the first index where:

```
array[index] >= x
```

### Function

```java
lowerBound(int[] arr, int x)
```

Example:

```
arr = [1,3,3,5,7]

x = 3

Output = 1
```

---

## Upper Bound

Finds the first index where:

```
array[index] > x
```

### Function

```java
upperBound(int[] arr, int x)
```

Example:

```
arr = [1,3,3,5,7]

x = 3

Output = 3
```

---

# 2. Disjoint Set Union (DSU)

DSU is used to maintain connected components efficiently.

## Features

- Path Compression
- Union by Size


## Operations

### Find

```java
find(x)
```

Returns the parent/root of a node.


### Union

```java
union(a,b)
```

Combines two different components.


## Applications

- Kruskal's Algorithm
- Cycle Detection
- Connected Components
- Graph Problems

---

# 3. Prefix and Suffix Sum

Class:

```
PrefixSum
```

## Prefix Sum

Creates cumulative sum from left to right.

Example:

Input:

```
[2,4,6,8]
```

Output:

```
[0,2,6,12,20]
```


Function:

```java
prefixSum(int[] arr)
```

---

## Suffix Sum

Creates cumulative sum from right to left.

Example:

Input:

```
[2,4,6,8]
```

Output:

```
[20,18,14,8,0]
```


Function:

```java
suffixSum(int[] arr)
```

---

# 4. Sliding Window Utilities

Class:

```
SW
```

Used for solving subarray and substring problems.


---

## Maximum Sum Fixed Window

Function:

```java
SW.maxSum(arr,k)
```

Finds maximum sum of subarray having size `k`.


Example:

```
arr = [2,1,5,1,3,2]

k = 3

Output = 9
```

---

## Minimum Sum Fixed Window

Function:

```java
SW.minSum(arr,k)
```

Finds minimum sum of subarray having size `k`.

---

## Longest Subarray With Sum ≤ K

Function:

```java
SW.longestSumLEK(arr,k)
```

Works for arrays containing positive numbers.

Example:

```
arr = [1,2,1,1,3]

k = 4

Output = 3
```

---

## Longest Substring Without Repeating Characters

Function:

```java
SW.unique(str)
```

Example:

```
Input:

abcabcbb

Output:

3
```

Longest substring:

```
abc
```

---

## Longest Substring With At Most K Distinct Characters

Function:

```java
SW.atMostK(str,k)
```

Example:

```
Input:

eceba

k = 2

Output:

3
```

---

# Example Usage

```java
int index = BinarySearch.lowerBound(arr, x);

int index2 = BinarySearch.upperBound(arr, x);

long[] prefix = PrefixSum.prefixSum(arr);

long[] suffix = PrefixSum.suffixSum(arr);

int answer = SW.maxSum(arr, k);

int length = SW.unique(str);
```

---

# Applications

These utilities are useful for:

- Binary Search Problems
- Array Manipulation
- Range Queries
- Subarray Problems
- String Problems
- Graph Algorithms
- Dynamic Programming
- Competitive Programming

---

# Competitive Programming Benefits

✅ Faster implementation  
✅ Avoid repeated coding  
✅ Reduces bugs during contests  
✅ Useful for Codeforces, LeetCode, CodeChef, HackerRank  


---

# Author

Java Competitive Programming Template
