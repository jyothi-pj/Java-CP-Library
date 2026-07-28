# Mathematical Utilities for Java Competitive Programming

This repository contains commonly used mathematical algorithms and utilities used in Competitive Programming.

The folder includes:

- Fast Power (Binary Exponentiation)
- GCD and LCM
- Sieve of Eratosthenes for Prime Generation

---

# 📂 Files Included

| File | Description |
|------|-------------|
| `FastPower.java` | Calculates power efficiently using Binary Exponentiation |
| `GCD.java` | Contains GCD and LCM functions |
| `Sieve.java` | Generates prime numbers using Sieve of Eratosthenes |

---

# 1. Fast Power (Binary Exponentiation)

Fast Power is an optimized method to calculate:

```
a^b
```

using repeated squaring.

Instead of multiplying `a` multiple times, it reduces the number of operations by dividing the exponent by 2 in each step.

---

## Function

```java
power(long a, long b)
```

---

## Example

```java
long ans = FastPower.power(2, 10);
```

Output:

```
1024
```

---

## Applications

Used in:

- Large exponent calculations
- Modular exponentiation
- Competitive Programming mathematics
- Number theory problems

---

# 2. GCD and LCM

Class:

```
GCD
```

Contains methods to calculate:

- Greatest Common Divisor (GCD)
- Least Common Multiple (LCM)

---

# Greatest Common Divisor (GCD)

GCD is the largest number that divides both numbers completely.

## Function

```java
gcd(long a, long b)
```

Example:

```java
long ans = GCD.gcd(12, 18);
```

Output:

```
6
```

---

# Least Common Multiple (LCM)

LCM is the smallest number divisible by both numbers.

## Function

```java
lcm(long a, long b)
```

Example:

```java
long ans = GCD.lcm(12, 18);
```

Output:

```
36
```

---

## Applications

Used in:

- Number theory problems
- Fraction calculations
- Divisibility problems
- Mathematical optimization problems

---

# 3. Sieve of Eratosthenes

Class:

```
Sieve
```

Used to find all prime numbers from:

```
1 to N
```

efficiently.

---

## Function

```java
sieve(int n)
```

Returns:

```
boolean array
```

where:

```
true  -> prime number
false -> not prime
```

---

## Example

```java
boolean[] prime = Sieve.sieve(10);
```

Prime numbers:

```
2 3 5 7
```

---

## Applications

Used in:

- Prime number queries
- Factorization problems
- Number theory
- Competitive Programming
- Precomputation techniques

---

# Example Usage

```java
// Fast Power
long result = FastPower.power(2, 5);


// GCD
long gcd = GCD.gcd(24, 36);


// LCM
long lcm = GCD.lcm(12, 15);


// Generate primes
boolean[] primes = Sieve.sieve(100);
```

---

# Common Competitive Programming Applications

These utilities help in solving:

- Prime Number Problems
- Divisibility Problems
- Modular Arithmetic
- Number Theory Problems
- Mathematical Optimization Problems

---

# Author

Java Competitive Programming Mathematics Template
