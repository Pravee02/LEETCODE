# Contains Duplicate

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an integer array `nums`, return `true` if any value appears **at least twice** in the array, and return `false` if every element is distinct.

 

Original
Java
 **Example 1:** 

 **Input:** nums = [1,2,3,1]

 **Output:** true

 **Explanation:** 

The element 1 occurs at the indices 0 and 3.

 **Example 2:** 

 **Input:** nums = [1,2,3,4]

 **Output:** false

 **Explanation:** 

All elements are distinct.

 **Example 3:** 

 **Input:** nums = [1,1,1,3,3,4,3,2,4,2]

 **Output:** true

 

 **Constraints:** 

- `1 <= nums.length <= 105`
- `-109 <= nums[i] <= 109`

## Solution

**Language:** Java  
**Runtime:** 14 ms (beats 92.21%)  
**Memory:** 108.2 MB (beats 25.26%)  
**Submitted:** 2026-12-27T14:58:25.186Z  

```java
class Solution {
    public boolean containsDuplicate(int[] nums) {
        
        // for(int i = 0; i < nums.length; i++)
        // {
        //     for(int j = i+1; j < nums.length; j++)
        //     {
        //         if(nums[i] == nums[j])
        //         {
        //             return true;
        //         }
        //     }
        // }
        // return false;

        HashSet<Integer> hash = new HashSet<>();
        for(int i = 0; i < nums.length; i++)
        {
            // if(hash.contains(nums[i]))
            // {
            //     return true;
            // }
            // hash.add(nums[i]);
            if (!hash.add(nums[i])) return true;
        }
        return false;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/contains-duplicate/)