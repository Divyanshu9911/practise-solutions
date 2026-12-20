# Pascal's Triangle

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

You are given an integer `numRows`.

Return the first `numRows` of **Pascal's triangle**.

In **Pascal's triangle**, each number is the sum of the two numbers directly above it and the first and last number on each row must be equal to 1, as shown below:

 

Original
Python3
 **Example 1:** 

```
Input: numRows = 5
Output: [[1],[1,1],[1,2,1],[1,3,3,1],[1,4,6,4,1]]

```

 **Example 2:** 

```
Input: numRows = 1
Output: [[1]]

```

 

 **Constraints:** 

- `1 <= numRows <= 30`

## Solution

**Language:** Python  
**Runtime:** 1 ms (beats 19.55%)  
**Memory:** 19.4 MB (beats 6.38%)  
**Submitted:** 2026-12-20T17:53:22.898Z  

```py

class Solution:
    def generate(self, numRows: int) -> list[list[int]]:
        result = []

        for i in range(numRows):
            row = [1] * (i + 1)

            for j in range(1, i):
                row[j] = result[i - 1][j - 1] + result[i - 1][j]

            result.append(row)

        return result

```

---

[View on LeetCode](https://leetcode.com/problems/pascals-triangle/)