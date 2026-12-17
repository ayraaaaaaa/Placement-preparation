# 1299. Replace Elements with Greatest Element on Right Side

**LeetCode Problem:** [1299. Replace Elements with Greatest Element on Right Side](https://leetcode.com/problems/replace-elements-with-greatest-element-on-right-side/)

| Attribute | Details |
|---|---|
| Difficulty | Easy |
| Topic | Arrays |
| Language | Java |
| Approach | Right-to-Left Traversal |

## Problem Statement

Given an array `arr`, replace every element with the greatest element among the elements to its right.

The last element should be replaced with `-1` because there are no elements to its right.

Return the modified array.

## Approach

1. Initialize a variable `max` with `-1`.
2. Traverse the array from right to left, starting from the second-last element.
3. Store the current element in a temporary variable `temp`.
4. Replace the current element with `max`, which represents the greatest element to its right.
5. Update `max` using `Math.max(max, temp)`.
6. Continue until the first element is processed.
7. Return the modified array.

## Java Concepts Used

- Arrays
- Reverse traversal
- For loop
- Temporary variable
- `Math.max()` function
- In-place array modification

## Complexity Analysis

- **Time Complexity:** O(n) — Each element is traversed once.
- **Space Complexity:** O(1) — Only a few extra variables are used, and the array is modified in place.

## Key Learning

- Learned how to traverse an array from right to left.
- Understood how to maintain a running maximum.
- Practiced in-place array modification.
- Learned how to preserve the current element before overwriting it.
- Optimized the solution by avoiding nested loops.

## Status

- [x] Problem solved
- [x] Approach understood
- [ ] Solution revised
