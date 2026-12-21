# 15. 3Sum

**LeetCode Problem:** [15. 3Sum](https://leetcode.com/problems/3sum/)

| Attribute | Details |
|---|---|
| Difficulty | Medium |
| Topic | Arrays, Sorting |
| Language | Java |
| Approach | Sorting + Two Pointers |

## Problem Statement

Given an integer array `nums`, return all unique triplets `[nums[i], nums[j], nums[k]]` such that:

- `i`, `j`, and `k` are distinct indices.
- `nums[i] + nums[j] + nums[k] == 0`.

The solution must not contain duplicate triplets.

## Approach

1. Create a result list to store the valid triplets.
2. Sort the input array using `Arrays.sort(nums)`.
3. Traverse the array using a `for` loop and fix the first element of the triplet using pointer `i`.
4. Skip duplicate values of `nums[i]` to avoid repeated triplets.
5. Initialize two pointers:
   - `left = i + 1`
   - `right = nums.length - 1`
6. Calculate the sum of the three elements.
7. If the sum is zero:
   - Add the triplet to the result list.
   - Move both pointers inward.
   - Skip duplicate values at both pointers.
8. If the sum is less than zero, increment `left` to increase the sum.
9. If the sum is greater than zero, decrement `right` to decrease the sum.
10. Continue until `left` and `right` meet.
11. Return the result list containing all unique triplets.

## Java Concepts Used

- Arrays
- Array sorting using `Arrays.sort()`
- ArrayList
- List and nested lists
- Two-pointer technique
- For loop
- While loop
- Conditional statements
- Duplicate handling
- `Arrays.asList()`

## Complexity Analysis

- **Time Complexity:** O(n²) — Sorting takes O(n log n), followed by a nested traversal using the outer loop and two pointers.
- **Space Complexity:** O(log n) auxiliary space for sorting, excluding the space required to store the output. The result list can contain O(n²) triplets in the worst case.

## Key Learning

- Learned how sorting simplifies three-sum problems.
- Understood how to fix one element and use two pointers to find the remaining pair.
- Practiced skipping duplicate elements to avoid repeated triplets.
- Learned how pointer movement depends on whether the sum is greater than or less than the target.
- Understood how to optimize a brute-force O(n³) approach to O(n²).
- Practiced storing unique triplets using nested lists in Java.

## Status

- [x] Problem solved
- [x] Approach understood
- [ ] Solution revised