# Check If N and Its Double Exist

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an array `arr` of integers, check if there exist two indices `i` and `j` such that :

- `i != j`
- `0 <= i, j < arr.length`
- `arr[i] == 2 * arr[j]`

 

Original
Java
 **Example 1:** 

```
Input: arr = [10,2,5,3]
Output: true
Explanation: For i = 0 and j = 2, arr[i] == 10 == 2 *5 == 2* arr[j]

```

 **Example 2:** 

```
Input: arr = [3,1,7,11]
Output: false
Explanation: There is no i and j that satisfy the conditions.

```

 

 **Constraints:** 

- `2 <= arr.length <= 500`
- `-103 <= arr[i] <= 103`

## Solution

**Language:** Java  
**Runtime:** 2 ms (beats 97.98%)  
**Memory:** 44.6 MB (beats 12.71%)  
**Submitted:** 2027-01-01T14:57:03.440Z  

```java
class Solution {
    public boolean checkIfExist(int[] arr) {
        HashSet<Integer> hs = new HashSet<>();
        for(int a : arr){
            if((a % 2 == 0 && hs.contains(a/2)) || hs.contains(a * 2)) 
                return true;
            hs.add(a);
        }
        return false;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/check-if-n-and-its-double-exist/)