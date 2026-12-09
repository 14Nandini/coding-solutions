# count-the-characters-in-each-word-in-a-given-sentence3451

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

_Description not available._

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-09T01:33:17.190Z  

```java
class Solution {
    ArrayList<Integer> wordLengths(String s) {
        // code here
        ArrayList<Integer>res = new ArrayList<>();
        int sum = 0;
        for(int i = 0;i<s.length();i++)
        {
            if(s.charAt(i)!=' ')
            {
                sum++;
            }
            else
            {
                res.add(sum);
                sum = 0;
            }
        }
        res.add(sum);
        return res;
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/count-the-characters-in-each-word-in-a-given-sentence3451/1)