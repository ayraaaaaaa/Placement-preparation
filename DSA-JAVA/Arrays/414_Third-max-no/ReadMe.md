# 414. Third Maximum Number

**LeetCode Problem:** [414. Third Maximum Number](https://leetcode.com/problems/third-maximum-number/)

| Attribute | Details |
|---|---|
| Difficulty | Easy |
| Topic | Arrays |
| Language | Java |
| Approach | Single Pass + Three Variables |

## Problem Statement

Given an integer array `nums`, return the third distinct maximum number in the array.

If the third distinct maximum does not exist, return the maximum number.

## Approach

1. Initialize three `Integer` variables:
   - `max1` to store the largest distinct number.
   - `max2` to store the second largest distinct number.
   - `max3` to store the third largest distinct number.
2. Initialize all three variables to `null` to indicate that no maximum has been found yet.
3. Traverse the array using a `for` loop.
4. Check whether the current element is already stored in any of the three maximum variables.
5. If the element is a duplicate, skip it using `continue`.
6. If the current element is greater than `max1` or `max1` is `null`:
   - Shift `max2` to `max3`.
   - Shift `max1` to `max2`.
   - Store the current element in `max1`.
7. Otherwise, if the element is greater than `max2` or `max2` is `null`:
   - Shift `max2` to `max3`.
   - Store the current element in `max2`.
8. Otherwise, if the element is greater than `max3` or `max3` is `null`, store it in `max3`.
9. After traversing the array:
   - If `max3` exists, return it.
   - Otherwise, return `max1`.

## Java Concepts Used

- Arrays
- `Integer` wrapper class
- Null values
- Single-pass traversal
- Conditional statements
- `continue` statement
- Variable shifting
- Duplicate handling

## Complexity Analysis

- **Time Complexity:** O(n) — The array is traversed once, and each element requires a constant number of comparisons.
- **Space Complexity:** O(1) — Only three variables are used to track the maximum values.

## Key Learning

- Learned how to find the third distinct maximum without sorting the array.
- Understood the difference between distinct maximum values and duplicate values.
- Practiced maintaining three maximum values simultaneously.
- Learned how to shift values between variables when a new maximum is found.
- Understood why `Integer` is used instead of primitive `int` to represent an uninitialized maximum using `null`.
- Optimized the solution from a sorting-based approach to a single-pass O(n) approach.

## Status

- [x] Problem solved
- [x] Approach understood
- [ ] Solution revised