 
# LeetCode 1346 — Check If N and Its Double Exist

**Difficulty:** Easy  
**Topic:** Arrays, Nested Loops  
**Language:** Java  
**Approach:** Brute Force

## Problem
Given an array of integers, check whether there exist two distinct indices `i` and `j` such that:

`arr[i] == 2 * arr[j]`

Return `true` if such a pair exists; otherwise, return `false`.

## Approach Used: Nested Loops

- Traverse the array using an outer loop.
- For every element, use an inner loop to compare it with the other elements.
- Check whether one element is double the other.
- If a valid pair is found, return `true`.
- If no pair is found after checking all combinations, return `false`.

## Time and Space Complexity

- **Time Complexity:** O(n²) — Nested loops compare elements pairwise.
- **Space Complexity:** O(1) — No additional data structure is used.

## Optimization Plan

The current solution uses brute force with nested loops.

**Future optimization:** Learn and implement a HashSet-based approach to reduce the average time complexity to O(n).

## Key Learnings

- Array traversal using nested loops.
- Pairwise element comparison.
- Understanding brute-force time complexity.
- Identifying opportunities for optimization.

## Progress

- [x] Brute-force solution implemented.
- [ ] Learn HashSet in Java.
- [ ] Optimize the solution using HashSet.
- [ ] Compare both approaches.