# Reverse String

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Write a function that reverses a string. The input string is given as an array of characters `s`.

You must do this by modifying the input array in-place with `O(1)` extra memory.

 

Original
Java
 **Example 1:** 

```
Input: s = ["h","e","l","l","o"]
Output: ["o","l","l","e","h"]

```

 **Example 2:** 

```
Input: s = ["H","a","n","n","a","h"]
Output: ["h","a","n","n","a","H"]

```

 

 **Constraints:** 

- 1 <= s.length <= 105
- s[i] is a printable ascii character.

## Solution

**Language:** Java  
**Runtime:** 1 ms (beats 92.07%)  
**Memory:** 48 MB (beats 21.51%)  
**Submitted:** 2026-12-09T16:47:00.248Z  

```java
class Solution {
    public void reverseString(char[] s) {
       for(int i=0; i<s.length/2;i++){
        char temp=s[i];
        s[i]=s[s.length-i-1];
        s[s.length-i-1]=temp;
       }
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/reverse-string/)