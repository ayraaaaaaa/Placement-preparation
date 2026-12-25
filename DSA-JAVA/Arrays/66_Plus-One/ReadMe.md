# Q66 – Plus One

**Date:** December 26, 2026  
**Language:** Java  
**Topic:** Arrays  
**Approach:** Right-to-left traversal with carry handling

## Problem Statement
You are given a large integer represented as an array of digits. Each element represents a digit of the integer.

Increment the integer by one and return the resulting array of digits.

## Approach
1. Start traversing the array from the last index.
2. If the current digit is not `9`, increment it by one and return the array.
3. If the current digit is `9`, replace it with `0` and continue to the previous digit.
4. If all digits are `9`, create a new array of size `digits.length + 1`.
5. Set the first element of the new array to `1` and return it.

## Java Concepts Used
- Arrays
- Reverse `for` loop
- Conditional statements
- Array manipulation
- Returning arrays

## Complexity Analysis
- **Time Complexity:** O(n) – In the worst case, every digit is traversed.
- **Space Complexity:** O(1) – No extra array is created except when all digits are `9`, where O(n) space is required.

## Key Learning
- Handle carry by traversing from right to left.
- When a digit is `9`, change it to `0` and continue.
- When all digits are `9`, the result requires an array of one extra digit.

## Status
- [x] Problem Solved
- [x] Java Implementation
- [x] Approach
- [x] Complexity Analysis
- [x] Key Learning

