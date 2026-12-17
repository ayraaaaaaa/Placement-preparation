# 905. Sort Array By Parity

**LeetCode Problem:** [905. Sort Array By Parity](https://leetcode.com/problems/sort-array-by-parity/)

| Attribute | Details |
|---|---|
| Difficulty | Easy |
| Topic | Arrays |
| Language | Java |
| Approach | Two Pointers |

## Problem Statement

Given an integer array `nums`, move all the even integers to the beginning of the array followed by all the odd integers.

Return any array that satisfies this condition.

## Approach

1. Initialize two pointers:
   - `i` at index 0.
   - `j` at the last index of the array.
2. Traverse the array while `i < j`.
3. If `nums[i]` is even, increment `i` because it is already in the correct position.
4. If `nums[j]` is odd, decrement `j` because it is already in the correct position.
5. Otherwise, the left element is odd and the right element is even:
   - Swap `nums[i]` and `nums[j]` using a temporary variable.
   - Increment `i` and decrement `j`.
6. Continue until the pointers meet.
7. Return the modified array.

## Java Concepts Used

- Arrays
- Two-pointer technique
- While loop
- Conditional statements
- Temporary variable
- Swapping array elements
- Modulus operator (`%`)

## Complexity Analysis

- **Time Complexity:** O(n) — Each pointer moves through the array at most once.
- **Space Complexity:** O(1) — The array is modified in-place using only a temporary variable.

## Key Learning

- Understood how two pointers can partition an array.
- Learned to place even numbers on the left and odd numbers on the right.
- Practiced swapping elements in-place.
- Understood how conditional checks help avoid unnecessary swaps.
- Learned that partitioning does not require fully sorting the array.
- Practiced solving array problems in linear time.

## Status

- [x] Problem solved
- [x] Approach understood
- [ ] Solution revised