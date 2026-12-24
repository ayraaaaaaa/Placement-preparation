# Java LinkedList Basics

**Date:** December 24, 2026  
**Language:** Java  
**Topic:** Linked List Fundamentals  
**Preparation Focus:** Fast and Slow Pointer Pattern

## Topics Studied

- [x] Introduction to Linked List
- [x] Node structure in Java
- [x] Head and traversal
- [x] Creating and connecting nodes
- [x] Traversing a Linked List
- [x] Basic Linked List operations
- [x] Understanding `next` pointers
- [x] Fast and Slow Pointer concept
- [ ] Practice Fast and Slow Pointer problems

## Linked List Structure in Java

```java
class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}
```

## Basic Concepts

- **Node:** Stores data and a reference to the next node.
- **Head:** Points to the first node in the Linked List.
- **Next:** Reference connecting one node to another.
- **Traversal:** Visiting nodes sequentially until `null` is reached.
- **Null:** Indicates the end of the Linked List.

## Fast and Slow Pointer Pattern

Two pointers traverse the Linked List at different speeds.

- **Slow Pointer:** Moves one node at a time.
- **Fast Pointer:** Moves two nodes at a time.

### Common Applications

- Finding the middle node
- Detecting a cycle
- Finding the starting point of a cycle
- Checking whether a Linked List is a palindrome

## Complexity

| Operation | Complexity |
|---|---|
| Traversal | O(n) |
| Search | O(n) |
| Insert at Head | O(1) |
| Delete at Head | O(1) |
| Extra Space for Traversal | O(1) |

## Key Learning

- Understood the basic structure and working of a Linked List in Java.
- Learned how nodes are connected using references.
- Studied the fundamentals of the Fast and Slow Pointer pattern.
- Prepared the foundation for solving Linked List DSA problems.

## Next Day's Plan

- [ ] Practice Fast and Slow Pointer pattern
- [ ] Find Middle of Linked List
- [ ] Detect Cycle in Linked List
- [ ] Solve additional Linked List problems

## Status

- [x] Basic Concepts Studied
- [x] Java Node Structure
- [] Fast and Slow Pointer Fundamentals
- [ ] Pattern-Based Problems Solved
