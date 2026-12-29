# Design HashSet

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Design a HashSet without using any built-in hash table libraries.

Implement `MyHashSet` class:

- `void add(key)` Inserts the value `key` into the HashSet.
- `bool contains(key)` Returns whether the value `key` exists in the HashSet or not.
- `void remove(key)` Removes the value `key` in the HashSet. If `key` does not exist in the HashSet, do nothing.

 

 **Example 1:** 

```
Input
["MyHashSet", "add", "add", "contains", "contains", "add", "contains", "remove", "contains"]
[[], [1], [2], [1], [3], [2], [2], [2], [2]]
Output
[null, null, null, true, false, null, true, null, false]

Explanation
MyHashSet myHashSet = new MyHashSet();
myHashSet.add(1); // set = [1]
myHashSet.add(2); // set = [1, 2]
myHashSet.contains(1); // return True
myHashSet.contains(3); // return False, (not found)
myHashSet.add(2); // set = [1, 2]
myHashSet.contains(2); // return True
myHashSet.remove(2); // set = [1]
myHashSet.contains(2); // return False, (already removed)
```

 

 **Constraints:** 

- `0 <= key <= 106`
- At most `104` calls will be made to `add`, `remove`, and `contains`.

## Solution

**Language:** Java  
**Runtime:** 13 ms (beats 89.88%)  
**Memory:** 53.7 MB (beats 48.80%)  
**Submitted:** 2026-12-29T02:04:29.511Z  

```java
import java.util.*;
class MyHashSet {
    // ArrayList<Integer> arr;
    
    // public MyHashSet() {
    //  arr = new ArrayList<>();

    // }
    
    // public void add(int key) {
    //     if(!(arr.contains(key)))
    //         arr.add(key);
    // }
    
    // public void remove(int key) {
    //     if(arr.contains(key))
    //         arr.remove(Integer.valueOf(key));
    // }
    
    // public boolean contains(int key) {
    //     if(arr.contains(key))
    //         return true;
        
    //     return false;
    // }
// }

    boolean arr[];
    
    public MyHashSet() {
     arr = new boolean[1_000_001];

    }
    
    public void add(int key) {
        arr[key] = true;
    }
    
    public void remove(int key) {
        arr[key] = false;
    }
    
    public boolean contains(int key) {
        return arr[key];
      
    }
}

/**
 * Your MyHashSet object will be instantiated and called as such:
 * MyHashSet obj = new MyHashSet();
 * obj.add(key);
 * obj.remove(key);
 * boolean param_3 = obj.contains(key);
 */
```

---

[View on LeetCode](https://leetcode.com/problems/design-hashset/)