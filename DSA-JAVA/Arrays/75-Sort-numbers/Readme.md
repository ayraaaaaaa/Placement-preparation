# LeetCode 75 – Sort Colors (Java)

**Date:** December 23, 2026  
**Language:** Java  
**Topic:** Arrays  
**Approach:** Three Pointers / Dutch National Flag Algorithm

## Problem Statement

Given an array `arr` containing `0`, `1`, and `2`, sort the array in-place so that all `0s` appear first, followed by all `1s`, and then all `2s`.

The solution must be performed without using an extra array.

### Example

**Input:**
`arr = [2, 0, 2, 1, 1, 0]`

**Output:**
`[0, 0, 1, 1, 2, 2]`

## Approach

- Initialize three pointers:
  - `i = 0` → tracks the position for `0s`.
  - `j = arr.length - 1` → tracks the position for `2s`.
  - `k = 0` → traverses the array.
- Traverse the array while `k <= j`.
- If `arr[k] == 0`, swap `arr[i]` and `arr[k]`, then increment both `i` and `k`.
- If `arr[k] == 1`, increment `k` because `1` is already in the correct region.
- If `arr[k] == 2`, swap `arr[k]` and `arr[j]`, then decrement `j`.
- Do not increment `k` after swapping with `j`, because the swapped element still needs to be checked.
- Continue until `k > j`.

## Java Concepts Used

- Arrays
- Three Pointers
- Dutch National Flag Algorithm
- While Loop
- If-Else Statements
- Swapping Elements
- In-Place Array Sorting

## Complexity Analysis

- **Time Complexity:** O(n)
- **Space Complexity:** O(1)

## Key Learning

- Learned to sort an array containing three distinct values in a single traversal.
- Practiced the Dutch National Flag Algorithm.
- Improved understanding of three-pointer movement.
- Used swapping to place `0s` at the beginning and `2s` at the end.
- Avoided using an extra array.
- Understood why the traversal pointer should not increment after swapping with the right pointer.

## Status

- [x] Problem Solved
- [x] Java Implementation
- [x] Three-Pointer Approach
- [x] In-Place Sorting
- [x] Complexity Analysis