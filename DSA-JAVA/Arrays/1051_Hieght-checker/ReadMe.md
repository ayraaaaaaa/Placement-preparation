# 1051. Height Checker

**LeetCode Problem:** [1051. Height Checker](https://leetcode.com/problems/height-checker/)

| Attribute | Details |
|---|---|
| Difficulty | Easy |
| Topic | Arrays, Sorting |
| Language | Java |
| Approach | Copy Array + Sorting |

## Problem Statement

Given an integer array `height` representing the heights of students in a line, return the number of indices where students are not standing in the order they would be in if the array were sorted in non-decreasing order.

## Approach

1. Create a new array `res` of the same length as the input array.
2. Copy all elements from `height` into `res`.
3. Sort the copied array using `Arrays.sort()`.
4. Initialize a variable `count = 0` to track mismatched positions.
5. Traverse both arrays using a `for` loop.
6. Compare the elements at the same index in `res` and `height`.
7. If the elements differ, increment `count`.
8. Return `count` as the number of positions where students are standing incorrectly.

## Java Concepts Used

- Arrays
- Array copying
- `Arrays.sort()` library function
- For loop
- Conditional statements
- Counter variable

## Complexity Analysis

- **Time Complexity:** O(n log n) — Copying takes O(n), sorting takes O(n log n), and comparison takes O(n).
- **Space Complexity:** O(n) — A separate array of length n is created to store the copied elements.

## Key Learning

- Learned how to compare an original array with its sorted version.
- Practiced copying arrays without modifying the original.
- Understood how sorting can help identify misplaced elements.
- Practiced counting mismatches using a counter variable.
- Learned to use Java's built-in `Arrays.sort()` function.

## Status

- [x] Problem solved
- [x] Approach understood
- [ ] Solution revised