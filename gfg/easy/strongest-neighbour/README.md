# Strongest Neighbour

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

You are given an array **arr[]** consisting of positive integers. Return the maximum of all adjacent pairs in the array.

 **Examples:** 

```
Input: arr[] = [1, 2, 2, 3, 4, 5]
Output: [2, 2, 3, 4, 5]
Explanation: Maximum of arr[0] and arr[1] is 2, that of arr[1] and arr[2] is 2,... and so on.
``` ```
Input: arr[] = [5, 5]
Output: [5]
Explanation: We only have two elements so max of 5 and 5 is 5 only.
```

## Solution

**Language:** Java  
**Runtime:** 1.63 s  
**Memory:** N/A  
**Submitted:** 2026-12-23T05:07:02.834Z  

```java
class Solution {
    public ArrayList<Integer> maxAdj(int[] arr) {
        // code here
        ArrayList<Integer> res = new ArrayList<Integer>();
        for(int i = 0; i < arr.length - 1; i++){
            if(arr[i] > arr[i+1]) res.add(arr[i]);
            else res.add(arr[i+1]);
        }
        return res;
    }
};
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/strongest-neighbour/1)