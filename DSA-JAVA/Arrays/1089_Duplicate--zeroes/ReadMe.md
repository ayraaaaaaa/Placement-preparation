# Duplicate Zeros

**LeetCode Problem:** [1089. Duplicate Zeros](https://leetcode.com/problems/duplicate-zeros/)

| Attribute | Details |
|---|---|
| Difficulty | Easy |
| Topic | Arrays |
| Language | Java |
| Approach | Two Pointers / In-place Modification |

## Problem Statement

Given a fixed-length integer array `arr`, duplicate every occurrence of zero and shift the remaining elements to the right.

Elements that move beyond the original array length must be discarded.

The input array must be modified in-place, and the method should not return anything.

## Example

**Input:**
```text
arr = [1,0,2,3,0,4,5,0]
```

**Output:**
```text
[1,0,0,2,3,0,0,4]
```

## Approach

The problem requires modifying the original array without changing its length.

A two-pointer approach can be used to avoid overwriting elements that have not yet been processed.

1. Count the number of zeros in the array.
2. Calculate the virtual length after duplicating all zeros.
3. Initialize one pointer at the end of the original array and another at the end of the virtual array.
4. Traverse the original array backwards.
5. Copy each element to its correct position.
6. Whenever a zero is encountered, write it twice.
7. Ignore positions that fall outside the original array boundaries.

## Java Concepts Used

- Arrays
- Two-pointer technique
- In-place modification
- Backward traversal
- Conditional statements
- Array indexing

## Complexity Analysis

- **Time Complexity:** O(n) – The array is traversed a constant number of times.
- **Space Complexity:** O(1) – The original array is modified without creating another array.

## Key Learnings

- Understood in-place array modification.
- Learned why backward traversal prevents overwriting unprocessed elements.
- Practiced the two-pointer technique.
- Understood how to handle array boundary conditions.

## Edge Cases

- Array containing no zeros.
- Array containing only zeros.
- Zero at the last position.
- Array containing a single element.

## Status

- [x] Problem solved
- [ ] Approach revised
- [x] Edge cases tested
- [x] Complexity analysis revised
