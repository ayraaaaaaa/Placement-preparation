# 344. Reverse String

**LeetCode Problem:** [344. Reverse String](https://leetcode.com/problems/reverse-string/)

| Attribute | Details |
|---|---|
| Difficulty | Easy |
| Topic | Strings |
| Language | Java |
| Approach | Two Pointers |

## Problem Statement

Write a function that reverses a string.

The input string is given as an array of characters `s`.

You must reverse the string in-place using O(1) extra memory.

## Approach

1. Initialize two pointers:
   - `i` at the beginning of the character array.
   - `j` at the last index of the array.
2. Traverse the array while `i < j`.
3. Store the character at index `i` in a temporary variable.
4. Swap the characters at indices `i` and `j`.
5. Increment `i` and decrement `j` to move both pointers inward.
6. Continue until both pointers meet or cross.
7. The character array is now reversed in-place.

## Java Concepts Used

- Character arrays
- Two-pointer technique
- While loop
- Temporary variable
- Swapping elements
- In-place array modification

## Complexity Analysis

- **Time Complexity:** O(n) — Each character is processed at most once during traversal.
- **Space Complexity:** O(1) — Only one temporary variable is used.

## Key Learning

- Learned how to reverse a character array in-place.
- Understood how two pointers work from opposite ends.
- Practiced swapping elements using a temporary variable.
- Learned how to reduce extra space by modifying the input directly.
- Understood that only half the array needs to be traversed for reversal.

## Status

- [x] Problem solved
- [x] Approach understood
- [ ] Solution revised