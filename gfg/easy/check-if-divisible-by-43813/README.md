# Divisibility by 4 Check

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a number in form of a string **s**. Check whether it is **divisible by 4** or not.

 **Examples :** 

```
Input: s = "1124"
Output: true
Explanation: The last two digits of "1124" are 24. Since 24 is divisible by 4, the given number is also divisible by 4. Hence, the output is true.

``` ```
Input: s = "7"
Output: false
Explanation: As 7 % 4 = 3, the number is not divisible by 4. Hence, the output is false.

```

## Solution

**Language:** Java  
**Runtime:** 0.16 s  
**Memory:** N/A  
**Submitted:** 2026-12-29T06:05:50.012Z  

```java
class Solution {
    boolean divisibleBy4(String s) {
        // code here
        int n = s.length();
        if(n == 1)
            return (s.charAt(0)-'0')%4 == 0;
        String last = s.substring(n-2);
        return Integer.parseInt(last) % 4 == 0;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/check-if-divisible-by-43813/1)