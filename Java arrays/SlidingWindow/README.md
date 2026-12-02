# Maximum Sum Subarray of Size K

## Problem Statement

Given an integer array and an integer `k`, find the maximum sum of any contiguous subarray of exactly size `k`.

## Example

**Input:**
```text
6
4 2 10 3 8 1
2
```

**Output:**
```text
13
```

**Explanation:**

All possible subarrays of size 2:

| Subarray | Sum |
|---|---:|
| {4, 2} | 6 |
| {2, 10} | 12 |
| {10, 3} | 13 |
| {3, 8} | 11 |
| {8, 1} | 9 |

The maximum sum is `13`, obtained from `{10, 3}`.

## Approach: Sliding Window Technique

1. Calculate the sum of the first `k` elements.
2. Store this sum as the initial maximum sum.
3. Slide the window one position at a time.
4. Remove the element leaving the window.
5. Add the new element entering the window.
6. Update the maximum sum using `Math.max()`.

### Key Logic

```java
windowSum = windowSum - arr[i - k] + arr[i];
maxSum = Math.max(maxSum, windowSum);
```

## Complexity Analysis

- **Time Complexity:** O(n)
- **Auxiliary Space Complexity:** O(1)

## Concepts Used

- Java Arrays
- Array Traversal
- For Loops
- Sliding Window Technique
- Math.max()
- Time and Space Complexity Analysis

## Edge Cases Tested

- All positive elements
- Negative elements
- Repeated elements
- Window size equal to array length

## Learning Outcome

Learned how to optimize the maximum sum subarray problem using the Sliding Window technique by efficiently updating the window sum instead of recalculating it for every subarray.
