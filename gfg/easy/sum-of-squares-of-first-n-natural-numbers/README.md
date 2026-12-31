# Sum of Squares of  n Natural

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an integer **n.** The task is to calculate the sum of the squares of the first   **n** natural numbers.

 **Examples:** 

```
Input: n = 2
Output: 5
Explanation: 12 + 22 = 5
``` ```
Input: n = 3
Output: 14
Explanation: 12 + 22 + 32 = 14
```

## Solution

**Language:** Java  
**Runtime:** 0.14 s  
**Memory:** N/A  
**Submitted:** 2026-12-31T15:28:42.865Z  

```java
class Solution {
    // Function to calculate the sum of squares of first 'number' natural numbers
    public int sumOfSquares(int number) {
        // code here
        int sum = 0;
        for(int i=1;i<=number;i++){
            sum+=i*i;
        }
      return sum;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/sum-of-squares-of-first-n-natural-numbers/1)