# Remove Duplicates from Sorted Array

**LeetCode Problem:** [26. Remove Duplicates from Sorted Array](https://leetcode.com/problems/remove-duplicates-from-sorted-array/)

| Attribute | Details |
|---|---|
| Difficulty | Easy |
| Topic | Arrays |
| Language | Java |
| Approach | Two Pointers / In-place Modification |

## Problem Statement

Given an integer array `nums` sorted in non-decreasing order, remove the duplicates in-place so that each unique element appears only once.

The relative order of the elements must be maintained.

Return the number of unique elements, `k`.

The first `k` elements of the modified array should contain the unique elements.

## Example

**Input:**
```text
nums = [1,1,2]
```

**Output:**
```text
2, nums = [1,2,_]
```

## Approach

Use the Two Pointers technique.

1. Initialize a pointer `k = 1` to track the position for the next unique element.
2. Traverse the array starting from index 1.
3. Compare the current element with the previous element.
4. If they are different, place the current element at index `k`.
5. Increment `k`.
6. Return `k` as the number of unique elements.

## Java Concepts Used

- Arrays
- Two-pointer technique
- In-place modification
- Array traversal
- Conditional statements

## Complexity Analysis

- **Time Complexity:** O(n) – The array is traversed once.
- **Space Complexity:** O(1) – Modification is performed in-place.

## Key Learnings

- Learned how to remove duplicates without using an additional array.
- Understood the two-pointer technique.
- Practiced maintaining the relative order of elements.
- Learned how to return the valid length of a modified array.

## Edge Cases

- Array containing only one element.
- Array containing all duplicate elements.
- Array containing no duplicates.
- Array containing negative numbers.

## Status

- [x] Problem solved
- [ ] Approach revised
- [x] Edge cases tested
- [x] Complexity analysis revised