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