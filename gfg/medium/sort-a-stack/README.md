# Sort Stack

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a stack of integers **st[]**. Sort the stack in ascending order (smallest element at the bottom and largest at the top).

 **Examples:** 

```
Input: st[] = [41, 3, 32, 2, 11]
Output: [41, 32, 11, 3, 2]
Explanation: After sorting, the smallest element (2) is at the bottom and the largest element (41) is at the top.

``` ```
Input: st[] = [3, 2, 1]
Output: [3, 2, 1]
Explanation: The stack is already sorted in ascending order.

```

## Solution

**Language:** Java  
**Runtime:** 0.37 s  
**Memory:** N/A  
**Submitted:** 2027-01-02T08:36:48.631Z  

```java
class Solution {
    public void sortStack(Stack<Integer> st) {
        Stack<Integer> temp = new Stack<>();
        if(st.isEmpty()) return;   
        temp.push(st.pop());
        while(!st.isEmpty()){
            int x = st.pop();
            while(!temp.isEmpty() && temp.peek() < x){
                st.push(temp.pop());
            }
            temp.push(x);
        }
        while(!temp.isEmpty()){
            st.push(temp.pop());
        }
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/sort-a-stack/1)