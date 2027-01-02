# LeetCode 142 – Linked List Cycle II

- **Platform:** LeetCode
- **Problem Number:** 142
- **Difficulty:** Medium
- **Topic:** Linked List, Two Pointers, Fast and Slow Pointer, Cycle Detection

## Problem Statement
Given the head of a linked list, return the node where the cycle begins.

If there is no cycle, return `null`.

Do not modify the linked list.

## Example

**Input:** `head = [3,2,0,-4]`, `pos = 1`

**Output:** Tail connects to node index 1.

**Explanation:** The cycle begins at the node with value `2`.

## Approach
Use **Floyd's Cycle Detection Algorithm** in two phases.

**Phase 1 – Detect the Cycle**
- Initialize `slow` and `fast` at `head`.
- Move `slow` one step and `fast` two steps.
- If both pointers meet, a cycle exists.
- If `fast` or `fast.next` becomes `null`, return `null`.

**Phase 2 – Find the Starting Node**
- Move `slow` back to `head`.
- Keep `fast` at the meeting point.
- Move both pointers one step at a time.
- The node where they meet again is the starting node of the cycle.

## Algorithm
1. Initialize `slow` and `fast` with `head`.
2. Traverse the linked list using the fast and slow pointers.
3. If both pointers meet, reset `slow` to `head`.
4. Move both pointers one step at a time.
5. Return the node where they meet.
6. If no cycle is detected, return `null`.

## Java Concepts Used
- Linked List traversal
- Node references
- `while` loops
- Null checking
- Fast and Slow Pointer technique
- Floyd's Cycle Detection Algorithm

## Complexity Analysis
- **Time Complexity:** O(n)
- **Space Complexity:** O(1)

## Key Learning
- Detecting a cycle and finding its starting node are two different steps.
- After the first meeting, resetting one pointer to `head` helps locate the cycle's starting node.
- Both pointers move at the same speed in the second phase.
- No extra data structure is required.

## Status
- [x] Problem Solved
- [x] Cycle Detection Understood
- [x] Cycle Starting Node Logic Implemented
- [ ] Revised
- [ ] Solve Independently

