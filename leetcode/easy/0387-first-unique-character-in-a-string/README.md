# First Unique Character in a String

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a string `s`, find the  **first**  non-repeating character in it and return its index. If it  **does not**  exist, return `-1`.

 

Original
Java
 **Example 1:** 

 **Input:**  s = "leetcode"

 **Output:**  0

 **Explanation:** 

The character `'l'` at index 0 is the first character that does not occur at any other index.

 **Example 2:** 

 **Input:**  s = "loveleetcode"

 **Output:**  2

 **Example 3:** 

 **Input:**  s = "aabb"

 **Output:**  -1

 

 **Constraints:** 

- 1 <= s.length <= 105
- s consists of only lowercase English letters.

## Solution

**Language:** Java  
**Runtime:** 66 ms (beats 5.34%)  
**Memory:** 46.3 MB (beats 70.98%)  
**Submitted:** 2026-12-14T12:24:29.114Z  

```java
class Solution {
    public int firstUniqChar(String s) {
      int index=-1;
      int i=0;
      int n=s.length();
      while(i<n){
        int j=0;
        while(j<n){
            if(s.charAt(i)==s.charAt(j)){
                index++;
            }
            j++;
            if(index>0){
                break;
            }
        }
        if(index==0){
            index=i;
            return index;
        }else{
            i++;
            index=-1;
        }
      }if (index== -1){
        return index;
      }
      return index;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/first-unique-character-in-a-string/)