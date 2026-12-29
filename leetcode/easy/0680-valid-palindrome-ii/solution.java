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
        int result = 10;
        int left = 0;
        int right = s.length() - 1;
        int count = 0;
        while(left < right)
        {
            if(s.charAt(left) != s.charAt(right))
            {
                if(count == 0){
                    result = skip(left,right,s);
                    count++;
                }
                if(result == -1){
                    return false;
                }
                if(result == 1)
                {
                    left++;
                }
                if(result == 0)
                {
                    right--;
                }
            }
            if(left == right )
            {
                return true;
            }
            left++;
            right--;
            if(left < right && count != 0 && s.charAt(left) != s.charAt(right))
            {
                return false;
            }
            result = 10;
        
        }
        return true;
    }

    public int skip(int left ,int right,String s)
    {
        if(isPalindrome(left+1,right,s))
        {
            return 1;
        }
        else if(isPalindrome(left,right-1,s))
        {
            return 0;
        }
        return -1;
    }
    public boolean isPalindrome(int left,int right,String s)   // new helper
    {
        while(left < right)
        {
            if(s.charAt(left) != s.charAt(right))
            {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}