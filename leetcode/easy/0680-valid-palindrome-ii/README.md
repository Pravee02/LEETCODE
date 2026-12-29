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
**Runtime:** 8 ms (beats 5.53%)  
**Memory:** 47.4 MB (beats 13.96%)  
**Submitted:** 2026-12-29T10:50:52.928Z  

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
        int result = 10;
        int left = 0;
        int right = s.length() - 1;
        int count = 0;
        while(left < right)
        {
            if(s.charAt(left) != s.charAt(right))
            {
                if(count == 0){
                    result = skip(left,right,s);
                    count++;
                }
                if(result == -1){
                    return false;
                }
                if(result == 1)
                {
                    left++;
                }
                if(result == 0)
                {
                    right--;
                }
            }
            if(left == right )
            {
                return true;
            }
            left++;
            right--;
            if(left < right && count != 0 && s.charAt(left) != s.charAt(right))
            {
                return false;
            }
            result = 10;
        
        }
        return true;
    }

    public int skip(int left ,int right,String s)
    {
        if(isPalindrome(left+1,right,s))
        {
            return 1;
        }
        else if(isPalindrome(left,right-1,s))
        {
            return 0;
        }
        return -1;
    }
    public boolean isPalindrome(int left,int right,String s)   // new helper
    {
        while(left < right)
        {
            if(s.charAt(left) != s.charAt(right))
            {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/valid-palindrome-ii/)