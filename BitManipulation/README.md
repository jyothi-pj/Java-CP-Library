# Bit Manipulation Utility Collection for Java Competitive Programming

This repository contains commonly used **Bit Manipulation techniques** implemented in Java for solving Competitive Programming problems.

Bit manipulation works directly with binary representation of numbers.

---

# 📂 Files Included

| File | Description |
|------|-------------|
| `BitTemplate.java` | Common bit manipulation operations |

---

# Bit Operations

## Check ith Bit

Checks whether a particular bit is set or not.

Function:

```java
checkBit(n,i)
```

Example:

```
n = 5

Binary:
101

Bit 0 = Set
Bit 1 = Not Set
```

---

# Set ith Bit

Makes the ith bit equal to 1.

Formula:

```java
n | (1 << i)
```

Function:

```java
setBit(n,i)
```

---

# Clear ith Bit

Makes the ith bit equal to 0.

Formula:

```java
n & ~(1 << i)
```

Function:

```java
clearBit(n,i)
```

---

# Toggle ith Bit

Changes:

```
0 → 1
1 → 0
```

Formula:

```java
n ^ (1 << i)
```

Function:

```java
toggleBit(n,i)
```

---

# Count Set Bits

Counts number of 1s in binary representation.

Function:

```java
countSetBits(n)
```

Example:

```
n = 7

Binary:
111

Answer:
3
```

---

# Brian Kernighan Algorithm

Optimized method to count set bits.

Function:

```java
countBitsFast(n)
```

---

# Check Power of Two

A number is power of two when:

```
n & (n-1) == 0
```

Function:

```java
isPowerOfTwo(n)
```

Example:

```
8 -> true

10 -> false
```

---

# XOR Utilities

Included:

- XOR till N
- XOR swapping
- Lowest set bit calculation

---

# Applications

Used in:

- XOR problems
- Bit masking
- Subset generation
- Number theory
- Competitive Programming
- Optimization problems

---

# Author

Java Competitive Programming Bit Manipulation Template
