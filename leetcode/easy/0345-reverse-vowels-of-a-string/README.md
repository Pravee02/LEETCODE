# Reverse Vowels of a String

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a string `s`, reverse only all the vowels in the string and return it.

The vowels are `'a'`, `'e'`, `'i'`, `'o'`, and `'u'`, and they can appear in both lower and upper cases, more than once.

 

Original
Java
 **Example 1:** 

 **Input:** s = "IceCreAm"

 **Output:** "AceCreIm"

 **Explanation:** 

The vowels in `s` are `['I', 'e', 'e', 'A']`. On reversing the vowels, s becomes `"AceCreIm"`.

 **Example 2:** 

 **Input:** s = "leetcode"

 **Output:** "leotcede"

 

 **Constraints:** 

- `1 <= s.length <= 3 * 105`
- `s` consist of **printable ASCII** characters.

## Solution

**Language:** Java  
**Runtime:** 3 ms (beats 85.37%)  
**Memory:** 46.2 MB (beats 31.60%)  
**Submitted:** 2026-12-22T03:20:04.194Z  

```java
class Solution {
    public String reverseVowels(String s) {
       // s = s.toLowerCase();
        char[] arr =s.toCharArray();
        int left = 0;
        int right = arr.length-1;


            while(left < right){
            while(arr[left] != 'a' && arr[left] != 'e' && arr[left] != 'i' && arr[left] != 'o' && arr[left] !='u' && left < right
            && arr[left] != 'A' && arr[left] != 'E' && arr[left] != 'I' && arr[left] != 'O' && arr[left] !='U')
            {
                left++;
            }
            while(arr[right] !='a' && arr[right] != 'e' && arr[right] != 'i' && arr[right] != 'o' && arr[right] !='u' && left < right
            && arr[right] != 'A' && arr[right] != 'E' && arr[right] != 'I' && arr[right] != 'O' && arr[right] !='U')
            {
                right --;
            }

            if (left < right){
                char temp = arr[left];
                arr[left] = arr[right];
                arr[right] = temp;
                left++;
                right--;
            }
                
            }
            String str = new String(arr);
            return str;
    } 
}

```

---

[View on LeetCode](https://leetcode.com/problems/reverse-vowels-of-a-string/)