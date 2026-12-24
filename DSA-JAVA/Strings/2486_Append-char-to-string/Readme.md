# LeetCode 2486 – Append Characters to String to Make Subsequence (Java)

**Date:** December 24, 2026  
**Language:** Java  
**Topic:** Strings  
**Approach:** Two Pointers

## Problem Statement

Given two strings `s` and `t`, return the minimum number of characters that need to be appended to the end of `s` so that `t` becomes a subsequence of `s`.

A subsequence is formed by deleting zero or more characters without changing the order of the remaining characters.

### Example

**Input:**
`s = "coaching"`
`t = "coding"`

**Output:**
`4`

**Explanation:**

The longest prefix of `t` that is already a subsequence of `s` is `"co"`. The remaining characters `"ding"` need to be appended, so the answer is `4`.

## Approach

- Initialize two pointers `i = 0` and `j = 0`.
- Pointer `i` traverses string `s`.
- Pointer `j` tracks the characters of string `t` that need to be matched.
- Traverse both strings while `i < s.length()` and `j < t.length()`.
- If `s.charAt(i) == t.charAt(j)`, increment `j` to match the next character of `t`.
- Increment `i` in every iteration to continue traversing `s`.
- After the loop, return `t.length() - j`.
- This gives the number of characters remaining in `t` that must be appended to `s`.

## Java Concepts Used

- Strings
- Two Pointers
- `charAt()` Method
- While Loop
- If Statements
- Subsequence Matching
- String Length Calculation

## Complexity Analysis

- **Time Complexity:** O(n + m)
- **Space Complexity:** O(1)

Where:
- `n` = length of string `s`
- `m` = length of string `t`

## Key Learning

- Practiced the two-pointer technique for string matching.
- Learned how to check whether characters of one string form a subsequence of another.
- Understood how to track matched characters using a pointer.
- Solved the problem without creating an additional string.
- Improved string traversal and sequence matching skills.

## Status

- [x] Problem Solved
- [x] Java Implementation
- [x] Two-Pointer Approach
- [x] Complexity Analysis