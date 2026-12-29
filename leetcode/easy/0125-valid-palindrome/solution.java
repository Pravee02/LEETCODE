class Solution {
    public boolean isPalindrome(String s) {
        s = s.toLowerCase();
        // StringBuffer sb = new StringBuffer();
        // for(int i = 0; i < s.length(); i++)
        // {
        //     if(s.charAt(i) >= 'a' && s.charAt(i) <= 'z')
        //     {
        //         sb.append(s.charAt(i));
        //     }
        //     if(s.charAt(i) >='0' && s.charAt(i) <= '9')
        //     {
        //         sb.append(s.charAt(i));
        //     }
        // }
        int left = 0;
        int right = s.length()-1;
        while(left < right)
        {
            //char c = s.charAt(right);
            //char l = s.charAt(left);
            while(left < right && !(s.charAt(right) >='a' && s.charAt(right) <='z' || (s.charAt(right) >= '0' && s.charAt(right) <= '9')))
            {
                right--;
            }

             while(left < right && !(s.charAt(left) >='a' && s.charAt(left) <='z' || (s.charAt(left) >= '0' && s.charAt(left) <= '9')))
            {
                left++;
            }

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