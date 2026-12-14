class Solution {
    public int[] twoSum(int[] nums, int target) {
        // for(int i =0;i<nums.length;i++)
        // {
        //     for(int j = i+1;j<nums.length;j++)
        //     {
        //         if(nums[i]+nums[j]==target)
        //         {
        //             return new int[]{i,j};
        //         }
        //     }
        // }
        // return new int[]{0};

        HashMap<Integer , Integer> hash = new HashMap<>();
        for(int i = 0; i < nums.length; i++)
        {
            int complement = target - nums[i];

            if(hash.containsKey(complement))      
            {
                return new int[]{hash.get(complement),i};
            }
            hash.put(nums[i] , i);
        }
        return new int[]{};
    }
}
        