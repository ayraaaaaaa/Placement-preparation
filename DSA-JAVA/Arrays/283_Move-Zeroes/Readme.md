# 283. Move Zeroes

**LeetCode Problem:** [283. Move Zeroes](https://leetcode.com/problems/move-zeroes/)

| Attribute | Details |
|---|---|
| Difficulty | Easy |
| Topic | Arrays |
| Language | Java |
| Approach | Two Pointers |

## Problem Statement

Given an integer array `nums`, move all zeroes to the end of it while maintaining the relative order of the non-zero elements.

The operation must be performed in-place without making a copy of the array.

## Approach

1. Initialize pointer `i = 0` to track the position where the next non-zero element should be placed.
2. Traverse the array using pointer `j` from index 0 to the end.
3. If `nums[j]` is non-zero:
   - Copy `nums[j]` to `nums[i]`.
   - Increment `i`.
4. After traversing the array, all non-zero elements are placed at the beginning in their original order.
5. Use a `while` loop to fill the remaining positions from `i` to the end with zeroes.
6. The array is modified in-place without using an additional array.

## Java Concepts Used

- Arrays
- Two-pointer technique
- For loop
- While loop
- Conditional statements
- In-place array modification

## Complexity Analysis

- **Time Complexity:** O(n) — The array is traversed once to move non-zero elements and at most once more to fill zeroes.
- **Space Complexity:** O(1) — Only one additional pointer variable is used.

## Key Learning

- Understood how to move zeroes to the end without creating a new array.
- Learned to maintain the relative order of non-zero elements.
- Practiced using a pointer to track the next insertion position.
- Understood how to overwrite array elements safely during traversal.
- Learned how to solve an array manipulation problem in linear time.

## Status

- [x] Problem solved
- [x] Approach understood
- [ ] Solution revised