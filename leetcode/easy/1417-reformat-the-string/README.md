# Reformat The String

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

You are given an alphanumeric string `s`. (**Alphanumeric string** is a string consisting of lowercase English letters and digits).

You have to find a permutation of the string where no letter is followed by another letter and no digit is followed by another digit. That is, no two adjacent characters have the same type.

Return *the reformatted string* or return **an empty string** if it is impossible to reformat the string.

 

Original
Java
 **Example 1:** 

```
Input: s = "a0b1c2"
Output: "0a1b2c"
Explanation: No two adjacent characters have the same type in "0a1b2c". "a0b1c2", "0a1b2c", "0c2a1b" are also valid permutations.

```

 **Example 2:** 

```
Input: s = "leetcode"
Output: ""
Explanation: "leetcode" has only characters so we cannot separate them by digits.

```

 **Example 3:** 

```
Input: s = "1229857369"
Output: ""
Explanation: "1229857369" has only digits so we cannot separate them by characters.

```

 

 **Constraints:** 

- `1 <= s.length <= 500`
- `s` consists of only lowercase English letters and/or digits.

## Solution

**Language:** Java  
**Runtime:** 12 ms (beats 18.91%)  
**Memory:** 47.3 MB (beats 17.82%)  
**Submitted:** 2026-12-29T05:26:56.892Z  

```java
class Solution {
    public String reformat(String s) {
        String res = "";
        Stack<Character> digit = new Stack<>();
        Stack<Character> alpha = new Stack<>();
        for(int i = 0; i < s.length(); i++){
            char ch = s.charAt(i);
            if(Character.isDigit(ch)) digit.push(ch);
            else alpha.push(ch);
        }
        if (Math.abs(digit.size() - alpha.size()) > 1) return "";
        int i = (digit.size() >= alpha.size()) ? 1 : 2;
        while(!digit.isEmpty() || !alpha.isEmpty()){
            if(i%2 == 0) res += alpha.pop();
            else res += digit.pop();
            i++;
        }
        return res;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/reformat-the-string/)