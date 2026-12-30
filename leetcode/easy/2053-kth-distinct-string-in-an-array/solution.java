class Solution {
    public String kthDistinct(String[] arr, int k) {
        int count = 0;
        boolean flag = false;
        for(int i = 0; i < arr.length; i++)
        {
            for(int j = 0; j < arr.length ; j++)
            {
                if(arr[i].equals(arr[j]) && i != j)
                {
                    flag = true;
                    break;
                }
            }
            if(!flag)
                {
                    count++;
                    if(count == k)
                    {
                        return arr[i];
                    }
                }
                flag = false;
        }
        String s = "";
        return s;
    }
}