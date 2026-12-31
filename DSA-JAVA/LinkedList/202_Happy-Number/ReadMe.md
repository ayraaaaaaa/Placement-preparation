# Happy Number

- **Platform:** LeetCode
- **Problem Number:** 202
- **Difficulty:** Easy
- **Topic:** Two Pointers, Fast and Slow Pointer, Cycle Detection

## Problem Statement
A happy number is a number that eventually reaches `1` when repeatedly replaced by the sum of the squares of its digits.

If the process enters a cycle that never reaches `1`, the number is not happy.

Return `true` if the number is happy, otherwise return `false`.

## Approach
- Initialize `slow` and `fast` with `n`.
- Move `slow` one step at a time using the sum of squares of digits.
- Move `fast` two steps at a time.
- If both pointers meet at `1`, return `true`.
- If they meet at another number, a cycle exists, so return `false`.
- Use a helper method to calculate the sum of squares of digits.

## Java Concepts Used
- `do-while` loop
- Helper methods
- Modulo operator `%`
- Integer division `/`
- Fast and slow pointer technique
- Cycle detection

## Complexity Analysis
- **Time Complexity:** O(log n) per transformation; cycle detection takes a bounded number of transformations.
- **Space Complexity:** O(1)

## Key Learning
- Fast and slow pointers can detect cycles in numerical sequences, not just linked lists.
- Repeated transformations can eventually form a cycle.
- A helper method makes digit processing easier to manage.

## Status
- [x] Solved
- [x] Approach understood
- [ ] Revised
- [ ] Solve independently
