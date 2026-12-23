# Sort Two Colors – Java

**Date:** December 23, 2026  
**Language:** Java  
**Topic:** Arrays  
**Approach:** Two Pointers

## Problem Statement

Given an array containing only 0s and 1s, rearrange the elements so that all 0s appear before all 1s.

The sorting should be performed in-place without using an extra array.

### Example

**Input:**
`nums = {0, 1, 1, 0, 1, 0, 1, 1}`

**Output:**
`{0, 0, 0, 1, 1, 1, 1, 1}`

## Approach

- Initialize two pointers `i = 0` and `j = nums.length - 1`.
- Traverse the array using a while loop while `i < j`.
- If `nums[i] == 0`, increment `i` because the element is already in the correct position.
- Otherwise, swap `nums[i]` with `nums[j]`.
- Decrement `j` after swapping.
- Continue until both pointers meet.

## Java Concepts Used

- Arrays
- Two Pointers
- While Loop
- If-Else Statements
- Swapping Elements
- In-Place Array Modification

## Complexity Analysis

- **Time Complexity:** O(n)
- **Space Complexity:** O(1)

## Key Learning

- Practiced the two-pointer technique.
- Learned to rearrange binary arrays using swapping.
- Improved understanding of pointer movement.
- Performed sorting without using an extra array.
- Strengthened in-place array manipulation skills.

## Status

- [x] Problem Solved
- [x] Java Implementation
- [x] Two-Pointer Approach
- [x] Complexity Analysis