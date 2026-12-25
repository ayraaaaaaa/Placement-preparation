# Q747 – Largest Number At Least Twice of Others

**Date:** December 25, 2026  
**Language:** Java  
**Topic:** Arrays  
**Approach:** Maximum Index + Linear Traversal

## Problem Statement
Given an integer array `nums`, find the largest element and check whether it is at least twice every other number.

Return the index of the largest element if the condition is satisfied; otherwise, return `-1`.

## Approach
1. Initialize `max = 0` to store the index of the largest element.
2. Traverse the array using a `for` loop.
3. Update `max` whenever a larger element is found.
4. Traverse the array again using a `while` loop.
5. Skip the maximum element using `j != max`.
6. If the largest element is less than twice any other element, return `-1`.
7. If all elements satisfy the condition, return `max`.

## Java Concepts Used
- Array traversal
- Maximum element index tracking
- `for` loop
- `while` loop
- Conditional statements
- Array indexing

## Complexity Analysis
- **Time Complexity:** O(n) – Two linear traversals.
- **Space Complexity:** O(1) – Constant extra variables.

## Key Learning
- Learned to track the index of the maximum element.
- Practiced checking a condition against all array elements.
- Used two separate traversals to find and validate the maximum.
- Learned to skip a particular index during array traversal.

## Status
- [x] Problem Solved
- [x] Java Implementation
- [x] Approach
- [x] Complexity Analysis
- [x] Key Learning
