class Solution {
    public boolean validPalindrome(String s) {
        if(s.length() == 1)
        {
            return true;
        }
        if(s.length() == 0)
        {
            return false;
        }
        boolean result = true;
        int left = 0;
        int right = s.length() - 1;
        
        while(left < right)
        {
            if(s.charAt(left) != s.charAt(right))
            {
                result = skip(left,right,s);
            }
            if(!result){
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    public boolean skip(int left ,int right,String s)
    {
        if(s.charAt(left+1) == s.charAt(right))
        {
            return true;
        }
        else if(s.charAt(left) == s.charAt(right-1))
        {
            return true;
        }
        return false;
    }
}