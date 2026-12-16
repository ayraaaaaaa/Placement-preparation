# Valid Mountain Array

**LeetCode Problem:** [941. Valid Mountain Array](https://leetcode.com/problems/valid-mountain-array/)

| Attribute | Details |
|---|---|
| Difficulty | Easy |
| Topic | Arrays |
| Language | Java |
| Approach | Two Pointers |

## Problem Statement

Given an integer array `arr`, return `true` if and only if it is a valid mountain array.

A valid mountain array must:
- Have at least 3 elements.
- Strictly increase before reaching the peak.
- Strictly decrease after reaching the peak.
- Have the peak somewhere between the first and last elements.

## Approach

1. Initialize two pointers:
   - `i` at index 0.
   - `j` at the last index.
2. If the array length is less than 3, return `false`.
3. Move pointer `i` forward while the elements are strictly increasing.
4. Move pointer `j` backward while the elements are strictly decreasing.
5. If neither pointer can move, use `break` to exit the loop.
6. Check three conditions:
   - `i != 0` ensures an increasing sequence exists.
   - `j != arr.length - 1` ensures a decreasing sequence exists.
   - `i == j` ensures both pointers meet at the same peak.
7. Return `true` if all conditions are satisfied; otherwise, return `false`.

## Java Concepts Used

- Arrays
- Two-pointer technique
- While loop
- Conditional statements
- Break statement
- Array indexing

## Complexity Analysis

- **Time Complexity:** O(n) — Both pointers traverse the array, processing each element at most once.
- **Space Complexity:** O(1) — No additional data structure is used.

## Key Learning

- Understood how two pointers can traverse an array from opposite ends.
- Learned to identify increasing and decreasing sequences simultaneously.
- Understood the importance of strict inequalities when checking mountain arrays.
- Learned how the `break` statement helps terminate a loop when neither pointer can move.
- Practiced validating edge cases such as duplicate elements and arrays without a valid peak.

## Status

- [x] Problem solved
- [x] Approach understood
- [ ] Solution revised