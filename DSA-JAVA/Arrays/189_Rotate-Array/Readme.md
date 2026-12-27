# Q189 – Rotate Array

**Date:** December 27, 2026  
**Language:** Java  
**Topic:** Arrays  
**Approaches:** Brute Force, Extra Array, Reversal Algorithm

## Problem Statement
Given an integer array `nums`, rotate the array to the right by `k` steps, where `k` is non-negative.

## Approach 1 – Brute Force

### Logic
1. Repeat the rotation `k` times.
2. Store the last element in a temporary variable.
3. Shift all remaining elements one position to the right.
4. Place the last element at index `0`.
5. Repeat until `k` rotations are completed.

### Complexity
- **Time Complexity:** O(n × k)
- **Space Complexity:** O(1)

## Approach 2 – Using Extra Array

### Logic
1. Find the array length `n`.
2. Update `k = k % n`.
3. Create a new array of size `n`.
4. Place each element at its rotated index using `(i + k) % n`.
5. Copy the new array back into the original array.

### Complexity
- **Time Complexity:** O(n)
- **Space Complexity:** O(n)

## Approach 3 – Reversal Algorithm

### Logic
1. Find the array length `n`.
2. Update `k = k % n`.
3. Reverse the entire array.
4. Reverse the first `k` elements.
5. Reverse the remaining `n-k` elements.
6. The array is now rotated to the right by `k` positions.

### Complexity
- **Time Complexity:** O(n)
- **Space Complexity:** O(1)

## Java Concepts Used
- Arrays
- Loops
- Two-pointer technique
- Swapping elements
- Helper methods
- In-place array manipulation
- Extra array

## Approach Comparison

| Approach | Time Complexity | Space Complexity |
|---|---|---|
| Brute Force | O(n × k) | O(1) |
| Extra Array | O(n) | O(n) |
| Reversal Algorithm | O(n) | O(1) |

## Key Learning
- Brute force rotates the array one step at a time.
- Extra array approach places elements directly at their rotated positions.
- Reversal algorithm performs rotation using three reversals.
- `k % n` handles cases where rotations exceed the array length.
- Reversal algorithm is the most space-efficient among these three approaches.

## Status
- [x] Approach 1 – Brute Force
- [x] Approach 2 – Extra Array
- [x] Approach 3 – Reversal Algorithm
- [x] Complexity Analysis
- [x] Approach Comparison


```
