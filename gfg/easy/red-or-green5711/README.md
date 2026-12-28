# Red OR Green

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a string **s** of length **n**, made up of only uppercase characters 'R' and 'G', where 'R' stands for Red and 'G' stands for Green. Find the minimum number of characters need to be changed so that the entire string becomes of the same colour.

 **Examples:** 

```
Input: s = "RGRGR"
Output: 2
Explanation: We need to change only the 2nd and 4th(1-index based) characters to 'R', so that the whole string becomes the same colour.
``` ```
Input: s = "GGGGGGR"
Output: 1
Explanation: We need to change only the last character to 'G' to make the string same-coloured.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-28T09:13:43.433Z  

```java
class Solution {
    public int redOrGreen(String s) {
        // code here
        int r = 0, g = 0;
        for(int i = 0; i < s.length(); i++){
            if(s.charAt(i) == 'R') r++;
            else g++;
        }
        if(r > g) return g;
        else return r;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/red-or-green5711/1)