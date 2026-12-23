class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer,Integer> map = new HashMap<>();
        int j = 1;
        int value = nums.length / 2;
        for(int i :  nums)
        {
            if(map.containsKey(i))
            {
                map.put(i , map.get(i) + 1);
                j++;
            }
            else{
                map.put(i ,1);
                
                
            }
            if( map.get(i) > value)
                return i;
        
    }
    return -1;
}
}