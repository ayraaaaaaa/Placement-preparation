# Find Numbers with Even Number of Digits

**LeetCode Problem:** [1295. Find Numbers with Even Number of Digits](https://leetcode.com/problems/find-numbers-with-even-number-of-digits/)

| Attribute | Details |
|---|---|
| Difficulty | Easy |
| Topic | Arrays |
| Language | Java |
| Approach | Digit Counting |

## Problem Statement

Given an array of integers `nums`, return how many of them contain an even number of digits.

## Approach

1. Initialize a variable `result` to 0.
2. Traverse each number in the array.
3. Initialize a digit counter for each number.
4. Use a while loop to count digits by repeatedly dividing the number by 10.
5. Check whether the digit count is even using the modulo operator `%`.
6. If the digit count is even, increment `result`.
7. Return the final result.

## Java Concepts Used

- Arrays
- For-each loop
- While loop
- Integer division
- Modulo operator (%)
- Conditional statements

## Complexity Analysis

Let n be the number of elements and d be the maximum number of digits in an element.

- **Time Complexity:** O(n × d) — Each number is processed digit by digit.
- **Space Complexity:** O(1) — Only constant extra variables are used.

## Key Learning

- Learned how to count digits using integer division.
- Practiced nested iteration.
- Understood the use of the modulo operator.
- Improved understanding of number manipulation.

## Status

- [x] Problem solved
- [x] Approach understood
- [ ] Solution revised

