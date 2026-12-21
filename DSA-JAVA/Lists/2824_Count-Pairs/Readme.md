# LeetCode 2824 — Count Pairs Whose Sum is Less than Target

**Difficulty:** Easy  
**Topic:** Arrays, Sorting, Two Pointers  
**Language:** Java  
**Approach:** Sorting + Two Pointers

## Problem
Given a 0-indexed integer array `nums` and an integer `target`, return the number of pairs `(i, j)` such that:

`0 <= i < j < nums.length`

`nums[i] + nums[j] < target`

## Approach Used: Sorting + Two Pointers

- Sort the array in ascending order.
- Initialize two pointers, `i = 0` and `j = nums.size() - 1`.
- Calculate the sum of elements at both pointers.
- If the sum is less than the target:
  - Count all valid pairs between `i` and `j` using `j - i`.
  - Move the left pointer forward.
- Otherwise, move the right pointer backward.
- Continue until both pointers meet.
- Return the final count.

## Time and Space Complexity

- **Time Complexity:** O(n log n) — Sorting takes O(n log n), and the two-pointer traversal takes O(n).
- **Space Complexity:** O(1) auxiliary space for the two-pointer traversal, excluding sorting implementation overhead.

## Optimization Plan

The current solution uses sorting and two pointers to count multiple valid pairs in one step.

**Future optimization:** Learn and implement a HashSet-based or alternative counting approach where applicable, and compare it with the current solution.

## Key Learnings

- Sorting helps simplify pair comparison.
- Two pointers can reduce nested-loop pair checking.
- When the sum is less than the target in a sorted array, multiple pairs can be counted at once.
- Understanding the difference between `int[]` and `List<Integer>` in Java.
- Using `nums.size()` and `nums.get(i)` for List operations.

## Progress

- [x] Brute-force pair counting understood.
- [x] Sorting + Two Pointers implemented.
- [x] Optimized pair counting using `j - i`.
- [x] Compare brute-force and two-pointer approaches.
- [ ] Practice more two-pointer problems.
