# Squares of a Sorted Array

**LeetCode Problem:** [977. Squares of a Sorted Array](https://leetcode.com/problems/squares-of-a-sorted-array/)

| Attribute | Details |
|---|---|
| Difficulty | Easy |
| Topic | Arrays |
| Language | Java |
| Approach | Two Pointers |

## Problem Statement

Given an integer array `nums` sorted in non-decreasing order, return an array of the squares of each number, also sorted in non-decreasing order.

## Approach

1. Create a new result array of the same length as the input array.
2. Initialize two pointers:
   - `left` at index 0.
   - `right` at the last index.
3. Compare the squares of the elements at both pointers.
4. Place the larger square at the current position from the end of the result array.
5. Move the corresponding pointer inward.
6. Repeat until all positions in the result array are filled.
7. Return the result array.

## Java Concepts Used

- Arrays
- Two-pointer technique
- For loop
- Conditional statements
- Array indexing

## Complexity Analysis

- **Time Complexity:** O(n) — Each element is processed once.
- **Space Complexity:** O(n) — A separate result array is created.

## Key Learning

- Understood the two-pointer technique.
- Learned how to handle negative numbers in sorted arrays.
- Practiced filling an array from right to left.
- Learned how to optimize a sorting problem from O(n log n) to O(n).

## Status

- [x] Problem solved
- [x] Approach understood
- [ ] Solution revised

