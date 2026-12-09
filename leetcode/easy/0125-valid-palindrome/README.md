# Valid Palindrome

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

A phrase is a  **palindrome**  if, after converting all uppercase letters into lowercase letters and removing all non-alphanumeric characters, it reads the same forward and backward. Alphanumeric characters include letters and numbers.

Given a string `s`, return `true` *if it is a  **palindrome**, or* `false` *otherwise*.

 

Original
Java
 **Example 1:** 

```
Input: s = "A man, a plan, a canal: Panama"
Output: true
Explanation: "amanaplanacanalpanama" is a palindrome.

```

 **Example 2:** 

```
Input: s = "race a car"
Output: false
Explanation: "raceacar" is not a palindrome.

```

 **Example 3:** 

```
Input: s = " "
Output: true
Explanation: s is an empty string "" after removing non-alphanumeric characters.
Since an empty string reads the same forward and backward, it is a palindrome.

```

 

 **Constraints:** 

- 1 <= s.length <= 2 * 105
- s consists only of printable ASCII characters.

## Solution

**Language:** Java  
**Runtime:** 3 ms (beats 90.54%)  
**Memory:** 44.3 MB (beats 44.73%)  
**Submitted:** 2026-12-09T18:03:59.719Z  

```java
class Solution {
    public boolean isPalindrome(String s) {
       String s1= s.toLowerCase();
        char [] a= s1.toCharArray();
        int i=0; 
       int j=a.length-1;
       while(i<=j){
        char temp=a[i];
        if(Character.isLetterOrDigit(a[i]) && Character.isLetterOrDigit(a[j] )){
            if(a[i]==a[j]){
                i++;
                j--;
            }else{
                return false;
            }
            
        }else if(Character.isLetterOrDigit(a[j])== false){
            j--;
            continue;
        }else{
            i++;
            continue;
        }
       }return true;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/valid-palindrome/)