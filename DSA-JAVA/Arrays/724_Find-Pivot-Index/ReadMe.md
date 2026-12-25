# Q724 – Find Pivot Index

**Date:** December 25, 2026  
**Language:** Java  
**Topic:** Arrays  
**Approach:** Left Sum + Right Sum

## Problem Statement
Given an integer array `nums`, find the pivot index where the sum of all elements strictly to the left equals the sum of all elements strictly to the right.

Return the leftmost pivot index. If no such index exists, return `-1`.

## Approach
1. Initialize `leftSum = 0` and `rightSum = 0`.
2. Calculate the total sum of all elements and store it in `rightSum`.
3. Traverse the array from left to right.
4. At each index, check if `leftSum == rightSum - nums[i]`.
5. If equal, return the current index as the pivot.
6. Otherwise, add the current element to `leftSum` and subtract it from `rightSum`.
7. If no pivot is found, return `-1`.

## Java Concepts Used
- Array traversal
- Running sum
- `for` loops
- Conditional statements
- Updating variables during iteration
- Returning an index

## Complexity Analysis
- **Time Complexity:** O(n) – Two linear traversals of the array.
- **Space Complexity:** O(1) – Uses constant extra variables.

## Key Learning
- Learned to calculate the total array sum in advance.
- Practiced maintaining left and right sums while traversing.
- Understood how to exclude the current element from both sides.
- Learned to find a pivot index without creating separate left and right arrays.
- Practiced updating sums efficiently in a single traversal after initialization.

## Status
- [x] Problem Solved
- [x] Java Implementation
- [x] Approach
- [x] Complexity Analysis
- [x] Key Learning
