# 125. Valid Palindrome

**LeetCode Problem:** [125. Valid Palindrome](https://leetcode.com/problems/valid-palindrome/)

| Attribute | Details |
|---|---|
| Difficulty | Easy |
| Topic | Strings |
| Language | Java |
| Approach | Two Pointers |

## Problem Statement

Given a string `s`, determine whether it is a palindrome after converting all uppercase letters into lowercase letters and removing all non-alphanumeric characters.

A palindrome reads the same forward and backward.

Return `true` if the string is a palindrome, otherwise return `false`.

## Approach

1. Initialize two pointers:
   - `i` at the beginning of the string.
   - `j` at the end of the string.
2. Traverse the string while `i < j`.
3. If the character at `i` is not a letter or digit, increment `i` to skip it.
4. If the character at `j` is not a letter or digit, decrement `j` to skip it.
5. Otherwise:
   - Convert both characters to lowercase using `Character.toLowerCase()`.
   - Compare the characters.
6. If the characters are different, return `false`.
7. If they match, move both pointers inward.
8. If the pointers meet or cross without finding a mismatch, return `true`.

## Java Concepts Used

- Strings
- Two-pointer technique
- `charAt()`
- `Character.isLetterOrDigit()`
- `Character.toLowerCase()`
- While loop
- Conditional statements
- Boolean return values

## Complexity Analysis

- **Time Complexity:** O(n) — Each pointer traverses the string at most once.
- **Space Complexity:** O(1) — No additional string or data structure is created.

## Key Learning

- Learned how to check a palindrome without reversing the string.
- Understood how two pointers compare characters from opposite ends.
- Practiced skipping unwanted characters during traversal.
- Learned to handle uppercase and lowercase letters using `Character.toLowerCase()`.
- Understood how to validate alphanumeric characters using `Character.isLetterOrDigit()`.
- Practiced solving string problems efficiently without extra space.

## Status

- [x] Problem solved
- [x] Approach understood
- [ ] Solution revised