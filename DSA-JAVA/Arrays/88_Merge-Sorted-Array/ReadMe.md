# Merge Sorted Array

**LeetCode Problem:** [88. Merge Sorted Array](https://leetcode.com/problems/merge-sorted-array/)

| Attribute | Details |
|---|---|
| Difficulty | Easy |
| Topic | Arrays |
| Language | Java |
| Approach | Two Pointers / In-place Merging |

## Problem Statement

You are given two integer arrays `nums1` and `nums2`, both sorted in non-decreasing order, and two integers `m` and `n`, representing the number of valid elements in each array.

Merge `nums2` into `nums1` so that the final array is sorted in non-decreasing order.

The final result must be stored inside `nums1` without returning a new array.

## Example

**Input:**
```text
nums1 = [1,2,3,0,0,0]
m = 3
nums2 = [2,5,6]
n = 3
```

**Output:**
```text
[1,2,2,3,5,6]
```

## Approach

Use the Two Pointers technique and traverse the arrays from the end.

1. Initialize three pointers:
   - `i = m - 1`: Last valid element of nums1.
   - `j = n - 1`: Last element of nums2.
   - `k = m + n - 1`: Last position of nums1.
2. Compare the elements at `nums1[i]` and `nums2[j]`.
3. Place the larger element at `nums1[k]`.
4. Move the corresponding pointer backwards.
5. Decrease `k` after every placement.
6. Continue until all elements of nums2 are merged.
7. If elements remain in nums2, copy them into nums1.

## Java Concepts Used

- Arrays
- Two-pointer technique
- In-place modification
- Backward traversal
- While loops
- Conditional statements

## Complexity Analysis

- **Time Complexity:** O(m + n) — Each element is processed at most once.
- **Space Complexity:** O(1) — The merging is performed in-place without an additional array.

## Key Learnings

- Learned how to merge two sorted arrays efficiently.
- Understood why backward traversal prevents overwriting existing elements.
- Practiced the two-pointer technique.
- Learned in-place array manipulation.
- Improved understanding of pointer movement and array boundaries.

## Edge Cases

- nums2 is empty.
- nums1 has no valid elements.
- All elements of nums2 are smaller than nums1.
- All elements of nums2 are greater than nums1.
- Both arrays contain duplicate values.

## Status

- [x] Problem solved
- [ ] Approach revised
- [x] Edge cases tested
- [x] Complexity analysis revised

