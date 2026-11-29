# One Odd Occuring

![Difficulty](https://img.shields.io/badge/Difficulty-Basic-red)

## Problem

Given an array of  **arr[]** positive integers where all numbers occur even number of times except one number which occurs odd number of times. Return that number.

 **Examples:** 

```
Input:arr[] = [1, 2, 3, 2, 3, 1, 3]
Output: 3
Explanation: 3 occurs three times.

```

```
Input:arr[] = [5, 7, 2, 7, 5, 2, 5]
Output: 5
Explanation: 5 occurs three times.

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-11-29T14:26:52.309Z  

```java
class Solution {
    // Method to find the element with odd occurrence in given array
    int getOddOccurrence(int[] arr) {
        // code here

        HashMap<Integer,Integer> hm = new HashMap<>();
        for(int a : arr){
            hm.put(a, hm.getOrDefault(a,0)+1);
        }
        for(Map.Entry<Integer, Integer> entry: hm.entrySet())
        {
            if(entry.getValue() % 2 != 0) return entry.getKey();
        }

        return -1;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/find-the-odd-occurence4820/1)