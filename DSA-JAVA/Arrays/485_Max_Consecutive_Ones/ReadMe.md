# Max Consecutive Ones

**LeetCode Problem:** [485. Max Consecutive Ones](https://leetcode.com/problems/max-consecutive-ones/)

| Attribute | Details |
|---|---|
| Difficulty | Easy |
| Topic | Arrays |
| Language | Java |
| Approach | Linear Traversal |

## Problem Statement

Given a binary array `nums`, return the maximum number of consecutive 1s in the array.

## Approach

1. Initialize two variables: `count` and `maxCount`, both to 0.
2. Traverse the array using a for-each loop.
3. If the current element is 1, increment `count`.
4. Update `maxCount` whenever the current count exceeds it.
5. If the current element is 0, reset `count` to 0.
6. Return `maxCount`.

## Java Concepts Used

- Arrays
- For-each loop
- Conditional statements
- Variable tracking
- Math.max()

## Complexity Analysis

- **Time Complexity:** O(n) — Each array element is visited once.
- **Space Complexity:** O(1) — Only two additional variables are used.

## Key Learning

- Practiced array traversal.
- Learned to maintain a running count.
- Understood how to track maximum consecutive elements.

## Status

- [x] Problem solved
- [x] Approach understood
- [ ] Solution revised


