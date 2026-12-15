# Perfect Number

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

A  **perfect number**  is a  **positive integer**  that is equal to the sum of its  **positive divisors**, excluding the number itself. A  **divisor**  of an integer `x` is an integer that can divide `x` evenly.

Given an integer `n`, return `true` *if* `n` *is a perfect number, otherwise return* `false`.

 

Original
Java
 **Example 1:** 

```
Input: num = 28
Output: true
Explanation: 28 = 1 + 2 + 4 + 7 + 14
1, 2, 4, 7, and 14 are all divisors of 28.

```

 **Example 2:** 

```
Input: num = 7
Output: false

```

 

 **Constraints:** 

- 1 <= num <= 108

## Solution

**Language:** Java  
**Runtime:** 2 ms (beats 96.06%)  
**Memory:** 41.4 MB (beats 72.78%)  
**Submitted:** 2026-12-15T10:11:04.084Z  

```java
class Solution {
    public boolean checkPerfectNumber(int num) {
        if (num <= 1) return false;
        int sum = 0;
        for(int i=1;i*i<=num;i++){
            if(num%i==0){
                if(num/i!=num && num/i!=i){
                    sum = sum+i+num/i;
                }
                else
                    sum = sum+i;
                
            }
        }
        if(sum == num)
            return true;
        else
            return false;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/perfect-number/)