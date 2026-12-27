# Q202 – Happy Number

**Date:** December 27, 2026  
**Language:** Java  
**Topic:** Math, Fast and Slow Pointers  
**Approach:** Floyd's Cycle Detection Algorithm

## Problem Statement
A happy number is a number that follows this process:

1. Replace the number with the sum of the squares of its digits.
2. Repeat the process until the number becomes `1` or enters a cycle.
3. If it reaches `1`, it is a Happy Number.
4. If it enters a cycle without reaching `1`, it is not a Happy Number.

Return `true` if `n` is a happy number, otherwise return `false`.

## Approach
1. Initialize `slow` and `fast` pointers with the number `n`.
2. Move the `slow` pointer one step by calculating the sum of squares of its digits.
3. Move the `fast` pointer two steps by applying `sumOfSquares()` twice.
4. Continue until both pointers meet.
5. If they meet at `1`, return `true`.
6. Otherwise, a cycle exists and the number is not happy.

### Helper Method – sumOfSquares()
- Extract the last digit using `n % 10`.
- Calculate the square of the digit.
- Add it to the total sum.
- Remove the last digit using `n / 10`.
- Repeat until all digits are processed.
- Return the sum of squares.

## Java Concepts Used
- `while` loop
- `do-while` loop
- Modulus operator `%`
- Integer division `/`
- Helper method
- Fast and Slow Pointer technique
- Cycle detection

## Complexity Analysis
- **Time Complexity:** O(log n) per digit transformation; overall cycle detection takes a finite number of transformations.
- **Space Complexity:** O(1) – Only two pointers and a few variables are used.

## Key Learning
- Happy Number can be solved using cycle detection.
- Fast and Slow Pointers help detect an infinite loop without using a HashSet.
- Floyd's Cycle Detection Algorithm can be applied to problems involving repeated transformations.
- The `do-while` loop ensures that pointers move before comparison.

## Status
- [x] Problem Solved
- [x] Java Implementation
- [x] Fast and Slow Pointer Approach
- [x] Helper Method
- [x] Complexity Analysis
- [x] Key Learning



