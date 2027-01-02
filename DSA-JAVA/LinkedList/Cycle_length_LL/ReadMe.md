# GFG – Find Length of Loop in Linked List

- **Platform:** GeeksforGeeks
- **Problem:** Find Length of Loop in Linked List
- **Difficulty:** Medium
- **Topic:** Linked List, Two Pointers, Fast and Slow Pointer, Cycle Detection

## Problem Statement
Given the head of a linked list, determine the length of the loop if a loop exists.

If there is no loop, return `0`.

## Approach
Use the **Fast and Slow Pointer technique (Floyd's Cycle Detection Algorithm)**.

- Initialize `slow` and `fast` pointers at `head`.
- Move `slow` one step at a time.
- Move `fast` two steps at a time.
- If both pointers meet, a loop exists.
- Initialize a counter `l = 1` and a temporary pointer at `slow.next`.
- Traverse the loop until `temp` reaches `slow` again, incrementing the counter at each step.
- Return the counter as the length of the loop.
- If no loop is detected, return `0`.

## Algorithm
1. Initialize `slow` and `fast` with `head`.
2. Traverse using the fast and slow pointers.
3. If `slow == fast`, a loop is detected.
4. Set `l = 1` and `temp = slow.next`.
5. Move `temp` forward and increment `l` until `temp == slow`.
6. Return `l`.
7. If the traversal ends without a meeting, return `0`.

## Java Concepts Used
- Linked List traversal
- Node references
- `while` loops
- Null checking
- Fast and Slow Pointer technique
- Cycle detection
- Counter variable

## Complexity Analysis
- **Time Complexity:** O(n)
- **Space Complexity:** O(1)

## Key Learning
- Floyd's Cycle Detection Algorithm can detect a loop without extra memory.
- Once the meeting point is found, traversing the loop once gives its length.
- The counter starts at `1` because the meeting node is already included.
- The same cycle detection logic can be extended to solve problems involving loop length and cycle starting position.

## Status
- [x] Problem Solved on GFG
- [x] Loop Detection Implemented
- [x] Loop Length Calculation Implemented
- [ ] Revised
- [ ] Solve Independently

