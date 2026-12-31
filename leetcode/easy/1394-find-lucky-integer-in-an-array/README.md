# Find Lucky Integer in an Array

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an array of integers `arr`, a **lucky integer** is an integer that has a frequency in the array equal to its value.

Return *the largest **lucky integer** in the array*. If there is no **lucky integer** return `-1`.

 

Original
Java
 **Example 1:** 

```
Input: arr = [2,2,3,4]
Output: 2
Explanation: The only lucky number in the array is 2 because frequency[2] == 2.

```

 **Example 2:** 

```
Input: arr = [1,2,2,3,3,3]
Output: 3
Explanation: 1, 2 and 3 are all lucky numbers, return the largest of them.

```

 **Example 3:** 

```
Input: arr = [2,2,2,3,3]
Output: -1
Explanation: There are no lucky numbers in the array.

```

 

 **Constraints:** 

- `1 <= arr.length <= 500`
- `1 <= arr[i] <= 500`

## Solution

**Language:** Java  
**Runtime:** 6 ms (beats 46.81%)  
**Memory:** 45 MB (beats 9.24%)  
**Submitted:** 2026-12-31T06:47:11.982Z  

```java
class Solution {
    public int findLucky(int[] arr) {
        HashMap<Integer, Integer> hm = new HashMap<>();
        for(int a : arr){
            hm.put(a, hm.getOrDefault(a, 0) + 1);
        }
        ArrayList<Integer> al = new ArrayList<>();
        for(int a : hm.keySet()){
            if(a == hm.get(a)) al.add(a);
        }
        if(al.size() > 0) return Collections.max(al);
        return -1;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/find-lucky-integer-in-an-array/)