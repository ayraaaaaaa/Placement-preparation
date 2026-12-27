# Q876 – Middle of the Linked List

**Date:** December 27, 2026  
**Language:** Java  
**Topic:** Linked List  
**Approach:** Fast and Slow Pointer Technique

## Problem Statement
Given the head of a singly linked list, return the middle node of the linked list.

If there are two middle nodes, return the second middle node.

## Approach
1. Initialize `slow` and `fast` pointers at the head of the linked list.
2. Move the `slow` pointer one step at a time.
3. Move the `fast` pointer two steps at a time.
4. Continue while `fast != null` and `fast.next != null`.
5. When the fast pointer reaches the end, the slow pointer will be at the middle node.
6. Return `slow`.

## Java Concepts Used
- Linked List
- ListNode
- References and pointers
- `while` loop
- Fast and Slow Pointer technique
- Null checking

## Complexity Analysis
- **Time Complexity:** O(n) – The fast pointer traverses the linked list.
- **Space Complexity:** O(1) – Only two pointers are used.

## Key Learning
- Fast and Slow Pointer technique helps find the middle of a linked list efficiently.
- The fast pointer moves twice as quickly as the slow pointer.
- For an even-length linked list, this approach returns the second middle node.
- No extra array or linked list storage is required.

## Status
- [x] Problem Solved
- [x] Java Implementation
- [x] Fast and Slow Pointer Approach
- [x] Complexity Analysis
- [x] Key Learning

```
