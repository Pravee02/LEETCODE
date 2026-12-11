# Valid Parentheses

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a string `s` containing just the characters `'('`, `')'`, `'{'`, `'}'`, `'['` and `']'`, determine if the input string is valid.

An input string is valid if:

- Open brackets must be closed by the same type of brackets.
- Open brackets must be closed in the correct order.
- Every close bracket has a corresponding open bracket of the same type.

 

Original
Java
 **Example 1:** 

 **Input:**  s = "()"

 **Output:**  true

 **Example 2:** 

 **Input:**  s = "()[]{}"

 **Output:**  true

 **Example 3:** 

 **Input:**  s = "(]"

 **Output:**  false

 **Example 4:** 

 **Input:**  s = "([])"

 **Output:**  true

 **Example 5:** 

 **Input:**  s = "([)]"

 **Output:**  false

 

 **Constraints:** 

- 1 <= s.length <= 104
- s consists of parentheses only '()[]{}'.

## Solution

**Language:** Java  
**Runtime:** 1 ms (beats 99.90%)  
**Memory:** 42.2 MB (beats 98.36%)  
**Submitted:** 2026-12-11T16:36:02.496Z  

```java
class Solution {
    public boolean isValid(String s) {
        char[] stack = new char[s.length()];
        int top = -1;
        boolean result = false;
        for(int i = 0; i < s.length() ; i++)
        {
            char ch = s.charAt(i);
            if(ch == '(' || ch == '[' || ch == '{' )
            {
                top++;
                stack[top] = ch;
                continue;
            }
            if((ch == ')' || ch == '}' || ch == ']' ) && (top == -1))
            {
                return false;
                
            }

            if((ch == ')' && stack[top] == '(')
                || (ch == ']'  && stack[top] == '[')
                || (ch == '}' && stack[top] == '{'))
            {
                top--;
            }
            else
            {
                result = false;
                break;
            }
        }
        if(top == -1)
        {
            result = true;
        }
        return result;
    }
}



```

---

[View on LeetCode](https://leetcode.com/problems/valid-parentheses/)