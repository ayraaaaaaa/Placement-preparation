# Strobogrammatic Number – Java

**Date:** December 23, 2026  
**Language:** Java  
**Topic:** Strings  
**Approach:** Two Pointers

## Problem Statement

A strobogrammatic number is a number that looks the same when rotated 180 degrees.

Given a string `s` representing a number, determine whether it is strobogrammatic.

Valid digit pairs after rotation are:
- `0` → `0`
- `1` → `1`
- `8` → `8`
- `6` → `9`
- `9` → `6`

### Example

**Input:**
`s = "69"`

**Output:**
`true`

**Explanation:**

When rotated 180 degrees, `69` becomes `69`, so it is strobogrammatic.

## Approach

- Initialize two pointers `i = 0` and `j = s.length() - 1`.
- Traverse the string using a while loop while `i <= j`.
- Store the characters at both pointers in `left` and `right`.
- Check whether the characters form a valid strobogrammatic pair.
- Valid pairs are `00`, `11`, `88`, `69`, and `96`.
- If the pair is valid, increment `i` and decrement `j`.
- If the pair is invalid, return `false`.
- If all pairs match, return `true`.

## Java Concepts Used

- Strings
- Two Pointers
- `charAt()` Method
- While Loop
- If-Else Statements
- Boolean Return Values
- Character Comparison

## Complexity Analysis

- **Time Complexity:** O(n)
- **Space Complexity:** O(1)

## Key Learning

- Practiced the two-pointer technique with strings.
- Learned to validate digit pairs from opposite ends.
- Understood the rotational symmetry of strobogrammatic numbers.
- Used direct character comparisons without creating an extra string.
- Improved string manipulation and validation skills.

## Status

- [x] Problem Solved
- [x] Java Implementation
- [x] Two-Pointer Approach
- [x] Complexity Analysis