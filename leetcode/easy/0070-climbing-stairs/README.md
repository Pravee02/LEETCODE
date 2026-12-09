# Climbing Stairs

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

You are climbing a staircase. It takes `n` steps to reach the top.

Each time you can either climb `1` or `2` steps. In how many distinct ways can you climb to the top?

 

Original
Java
 **Example 1:** 

```
Input: n = 2
Output: 2
Explanation: There are two ways to climb to the top.
1. 1 step + 1 step
2. 2 steps

```

 **Example 2:** 

```
Input: n = 3
Output: 3
Explanation: There are three ways to climb to the top.
1. 1 step + 1 step + 1 step
2. 1 step + 2 steps
3. 2 steps + 1 step

```

 

 **Constraints:** 

- 1 <= n <= 45

## Solution

**Language:** Java  
**Runtime:** 0 ms (beats 100.00%)  
**Memory:** 41.8 MB (beats 14.53%)  
**Submitted:** 2026-12-09T17:37:29.684Z  

```java
class Solution {
    public int climbStairs(int n) {
        
        // if(n <= 1)
        // {
        //     return 1;
        // }
        // int prev = climbStairs(n-1);
        // int beforePrv = climbStairs(n-2);
        // int result = prev + beforePrv;
        // return result;

    //     if (n < 0) {
    //     return 0;
    // }
    // if (n <= 1) {
    //     return 1;
    // }
    // int[] dp = new int[n + 1];          // dp[i] = ways to reach step i
    // dp[0] = 1;
    // dp[1] = 1;
    // for (int i = 2; i <= n; i++) {
    //     dp[i] = dp[i - 1] + dp[i - 2];
    // }
    // int ways = dp[n];
    // return ways;


    if(n <= 1)
    {
        return 1;
    }
    int prev1 = 2;
    int prev2 = 1;
    for(int i = 3; i <= n; i++)
    {
        int current = prev1 + prev2;
        prev2 = prev1;
        prev1 = current;
        
    }
    return prev1;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/climbing-stairs/)