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