# URLify String

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a string **s**, replace all the spaces in the string with '%20'.

 **Examples:** 

```
Input: s = "i love programming"
Output: "i%20love%20programming"
Explanation: The 2 spaces are replaced by '%20'

``` ```
Input: s = "Mr Benedict Cumberbatch"
Output: "Mr%20Benedict%20Cumberbatch"
Explanation: The 2 spaces are replaced by '%20'
```

## Solution

**Language:** Java  
**Runtime:** 0.21 s  
**Memory:** N/A  
**Submitted:** 2026-12-25T14:52:58.938Z  

```java
class Solution {
    String URLify(String s) {
        return s.replaceAll("\\s+","%20");
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/urlify-a-given-string--141625/1)