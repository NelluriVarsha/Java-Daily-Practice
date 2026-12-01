# Product of Array Except Self

## Problem Statement
Given an integer array, construct a new array where each element contains the product of all elements of the original array except the element at that index.

### Example

**Input:**
```text
4
1 2 3 4
```

**Output:**
```text
[24, 12, 8, 6]
```

**Explanation:**

- Index 0: 2 × 3 × 4 = 24
- Index 1: 1 × 3 × 4 = 12
- Index 2: 1 × 2 × 4 = 8
- Index 3: 1 × 2 × 3 = 6

## Approach: Prefix and Suffix Products

1. Initialize `prefix` and `suffix` to 1.
2. Traverse the array from left to right and store the prefix product in the result array.
3. Traverse the array from right to left and multiply each result element by the suffix product.
4. Update the suffix product after processing each element.

## Java Concepts Used
- Arrays
- For Loops
- Prefix and Suffix Products
- Array Traversal

## Complexity Analysis
- **Time Complexity:** O(n)
- **Auxiliary Space Complexity:** O(1), excluding the output array.

## Special Cases
- Handles arrays containing zero.
- Handles negative numbers.
- Does not use division.

## Learning Outcome
Learned how to solve an array problem efficiently using prefix and suffix products with two traversals, achieving linear time complexity.
