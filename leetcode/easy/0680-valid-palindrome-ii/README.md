# Valid Palindrome II

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a string `s`, return `true` *if the* `s` *can be palindrome after deleting **at most one** character from it*.

 

Original
Java
 **Example 1:** 

```
Input: s = "aba"
Output: true

```

 **Example 2:** 

```
Input: s = "abca"
Output: true
Explanation: You could delete the character 'c'.

```

 **Example 3:** 

```
Input: s = "abc"
Output: false

```

 

 **Constraints:** 

- `1 <= s.length <= 105`
- `s` consists of lowercase English letters.

## Solution

**Language:** Java  
**Runtime:** 0 ms  
**Memory:** 41.8 MB  
**Submitted:** 2026-12-29T10:04:36.092Z  

```java
class Solution {
    public boolean validPalindrome(String s) {
        if(s.length() == 1)
        {
            return true;
        }
        if(s.length() == 0)
        {
            return false;
        }
        boolean result = true;
        int left = 0;
        int right = s.length() - 1;
        
        while(left < right)
        {
            if(s.charAt(left) != s.charAt(right))
            {
                result = skip(left,right,s);
            }
            if(!result){
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    public boolean skip(int left ,int right,String s)
    {
        if(s.charAt(left+1) == s.charAt(right))
        {
            return true;
        }
        else if(s.charAt(left) == s.charAt(right-1))
        {
            return true;
        }
        return false;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/valid-palindrome-ii/)