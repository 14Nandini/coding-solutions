# Concatenate and Reverse

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given two strings **s1** and **s2**, join s1 and s2 into one string, reverse it, and return the reversed string.

 **Examples:** 

```
Input: s1 = "Geeks", s2 = "forGeeks"
Output: "skeeGrofskeeG" 
Explanation: Joining s1 and s2 to get "GeeksforGeeks" then reversing it to "skeeGrofskeeG".

``` ```
Input: s1 = "Practice", s2 = "Geeks"
Output: "skeeGecitcarP"
Explanation: Joining s1 and s2 to get "PracticeGeeks" then reversing it to"skeeGecitcarP".
```

## Solution

**Language:** Java  
**Runtime:** 0.11 s  
**Memory:** N/A  
**Submitted:** 2026-12-27T06:20:35.936Z  

```java
class Solution {
    public String concatReverse(String s1, String s2) {
        // code here
        String str = s1.concat(s2);
        return new StringBuilder(str).reverse().toString();
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/java-strings-set-15112/1)