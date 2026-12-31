# LeetCode 141 – Linked List Cycle

- **Platform:** LeetCode
- **Problem Number:** 141
- **Difficulty:** Easy
- **Topic:** Linked List, Two Pointers, Fast and Slow Pointer

## Problem Statement
Given the head of a linked list, determine whether the linked list contains a cycle.

Return `true` if a cycle exists, otherwise return `false`.

## Example

**Input:** `head = [3,2,0,-4]`, `pos = 1`

**Output:** `true`

**Explanation:** The tail connects to the node at index 1, forming a cycle.

## Approach
Use the Fast and Slow Pointer technique (Floyd's Cycle Detection Algorithm).

- Initialize both pointers at `head`.
- Move `slow` one step at a time.
- Move `fast` two steps at a time.
- If both pointers meet, a cycle exists.
- If `fast` or `fast.next` becomes `null`, no cycle exists.

## Algorithm
1. Create `slow` and `fast` pointers.
2. Traverse while `fast != null` and `fast.next != null`.
3. Move `slow` by one node and `fast` by two nodes.
4. Check if `slow == fast`. If yes, return `true`.
5. If the loop ends, return `false`.

## Java Concepts Used
- Linked List traversal
- Node references
- `while` loop
- Null checking
- Two Pointer technique

## Complexity Analysis
- **Time Complexity:** O(n)
- **Space Complexity:** O(1)

## Key Learning
- Fast and slow pointers help detect cycles without extra memory.
- Pointer comparison checks whether both refer to the same node.
- Always check `fast` and `fast.next` before moving two steps.

## Status
- [x] Problem Solved
- [x] Approach Understood
- [ ] Revised
- [ ] Solve Independently

