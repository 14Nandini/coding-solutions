# Occurrences of Consecutive 3 Numbers

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an integer array **arr[]**, count the number of distinct special integers. An integer **x** is called a special integer if x - 1, x, and x + 1 are all present in the array. Return the number of distinct special integers.

 **Examples:** 

```
Input: arr[] = [1, 2, 3, 3, 4]
Output: 2
Explanation: The special integers in this arr are 2 and 3.
``` ```
Input: arr[] = [2, 3, 5, 7]
Output: 0
Explanation: There is no special integer in this arr.
```

## Solution

**Language:** Java  
**Runtime:** 0.3 s  
**Memory:** N/A  
**Submitted:** 2026-12-31T09:23:32.056Z  

```java
class Solution {
    public int specialIntegers(int[] arr) {
        // code here
        HashSet<Integer> hs = new HashSet<>();
        for(int a : arr) hs.add(a);
        int count = 0;
        for(int a : hs){
            if(hs.contains(a+1) && hs.contains(a-1)) count++;
        }
        return count;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/special-integers/1)