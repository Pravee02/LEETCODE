# Valid Palindrome

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

A phrase is a **palindrome** if, after converting all uppercase letters into lowercase letters and removing all non-alphanumeric characters, it reads the same forward and backward. Alphanumeric characters include letters and numbers.

Given a string `s`, return `true` *if it is a **palindrome**, or* `false` *otherwise*.

 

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

- `1 <= s.length <= 2 * 105`
- `s` consists only of printable ASCII characters.

## Solution

**Language:** Java  
**Runtime:** 3 ms (beats 93.35%)  
**Memory:** 44.3 MB (beats 40.63%)  
**Submitted:** 2026-12-29T02:35:55.542Z  

```java
class Solution {
    public boolean isPalindrome(String s) {
        s = s.toLowerCase();
        // StringBuffer sb = new StringBuffer();
        // for(int i = 0; i < s.length(); i++)
        // {
        //     if(s.charAt(i) >= 'a' && s.charAt(i) <= 'z')
        //     {
        //         sb.append(s.charAt(i));
        //     }
        //     if(s.charAt(i) >='0' && s.charAt(i) <= '9')
        //     {
        //         sb.append(s.charAt(i));
        //     }
        // }
        int left = 0;
        int right = s.length()-1;
        while(left < right)
        {
            //char c = s.charAt(right);
            //char l = s.charAt(left);
            while(left < right && !(s.charAt(right) >='a' && s.charAt(right) <='z' || (s.charAt(right) >= '0' && s.charAt(right) <= '9')))
            {
                right--;
            }

             while(left < right && !(s.charAt(left) >='a' && s.charAt(left) <='z' || (s.charAt(left) >= '0' && s.charAt(left) <= '9')))
            {
                left++;
            }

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

[View on LeetCode](https://leetcode.com/problems/valid-palindrome/)