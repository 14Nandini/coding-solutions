# Queue Fill and Empty

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an array **arr[]**, implement the functions: **fillQ():** Enqueue all elements of the array into a queue and return the queue. **emptyQ():** Dequeue all elements from the queue and print them in a single line, separated by spaces, followed by a newline.

 **Examples:** 

```
Input: arr[] = [1, 2, 3, 4, 5] 
Output: [1, 2, 3, 4, 5] 
``` ```
Input: arr[] = [1, 6, 43, 1, 2, 0, 5]
Output: [1, 6, 43, 1, 2, 0, 5]
```

## Solution

**Language:** Java  
**Runtime:** 0.3 s  
**Memory:** N/A  
**Submitted:** 2026-12-20T15:07:43.054Z  

```java
class Solution {

    public Queue<Integer> fillQ(int[] arr) {
        
        Queue<Integer> q = new LinkedList<>();
        for (int num : arr) {
            q.add(num);
        }
        return q;
    }

    public void emptyQ(Queue<Integer> q) {
        while (!q.isEmpty()) {
            System.out.print(q.peek() + " ");
            q.remove();
        }
        System.out.println();
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/queue-designer/1)