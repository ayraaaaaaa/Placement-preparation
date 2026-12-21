# 167. Two Sum II - Input Array Is Sorted

**LeetCode Problem:** [167. Two Sum II - Input Array Is Sorted](https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/)

| Attribute | Details |
|---|---|
| Difficulty | Medium |
| Topic | Arrays |
| Language | Java |
| Approach | Two Pointers |

## Problem Statement

Given a 1-indexed array of integers `numbers` that is sorted in non-decreasing order, find two numbers that add up to a given `target`.

Return the indices of the two numbers as an integer array `[index1, index2]`.

- The indices must be 1-indexed.
- `index1` must be less than `index2`.
- Exactly one solution exists.
- The same element cannot be used twice.

## Approach

1. Initialize two pointers:
   - `i` at the beginning of the array.
   - `j` at the last index of the array.
2. Create an integer array `arr` of size 2 to store the result.
3. Traverse the array while `i < j`.
4. Calculate the sum of the elements at both pointers.
5. If the sum equals the target:
   - Store `i + 1` and `j + 1` in the result array.
   - Return the result.
6. If the sum is greater than the target, decrement `j` to reduce the sum.
7. If the sum is less than the target, increment `i` to increase the sum.
8. Continue until the correct pair is found.

## Java Concepts Used

- Arrays
- Two-pointer technique
- While loop
- Conditional statements
- Array indexing
- Returning an integer array
- Sorted array properties

## Complexity Analysis

- **Time Complexity:** O(n) — Each pointer moves through the array at most once.
- **Space Complexity:** O(1) — Only a fixed-size result array and a few variables are used.

## Key Learning

- Learned how to find a target sum using two pointers.
- Understood how a sorted array helps optimize searching.
- Practiced moving pointers based on whether the sum is greater or smaller than the target.
- Learned the difference between 0-based and 1-based indexing.
- Understood how to reduce a brute-force O(n²) solution to O(n).
- Practiced returning indices instead of array elements.

## Status

- [x] Problem solved
- [x] Approach understood
- [ ] Solution revised<