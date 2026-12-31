# LeetCode 876 – Middle of the Linked List

- **Platform:** LeetCode
- **Problem Number:** 876
- **Difficulty:** Easy
- **Topic:** Linked List, Two Pointers, Fast and Slow Pointer

## Problem Statement
Given the head of a singly linked list, return the middle node of the linked list.

If there are two middle nodes, return the second middle node.

## Example

**Input:** `head = [1,2,3,4,5]`

**Output:** `[3,4,5]`

**Explanation:** The middle node is 3.

## Approach
Use the Fast and Slow Pointer technique.

- Initialize both pointers at `head`.
- Move `slow` one node at a time.
- Move `fast` two nodes at a time.
- When `fast` reaches the end of the list, `slow` will be at the middle node.
- For an even-length list, this approach returns the second middle node.

## Algorithm
1. Initialize `slow` and `fast` to `head`.
2. Traverse while `fast != null` and `fast.next != null`.
3. Move `slow` one step forward.
4. Move `fast` two steps forward.
5. Return `slow`.

## Java Concepts Used
- Linked List traversal
- Node references
- `while` loop
- Null checking
- Fast and Slow Pointer technique

## Complexity Analysis
- **Time Complexity:** O(n)
- **Space Complexity:** O(1)

## Key Learning
- Fast and slow pointers find the middle of a linked list in one traversal.
- The fast pointer moves twice as fast as the slow pointer.
- This approach automatically returns the second middle node for even-length lists.

## Status
- [x] Problem Solved
- [x] Approach Understood
- [ ] Revised
- [ ] Solve Independently


