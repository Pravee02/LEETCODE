class Solution {
    public boolean isPalindrome(String s) {
        s = s.toLowerCase();
        StringBuffer sb = new StringBuffer();
        for(int i = 0; i < s.length(); i++)
        {
            if(s.charAt(i) >= 'a' && s.charAt(i) <= 'z')
            {
                sb.append(s.charAt(i));
            }
            if(s.charAt(i) >='0' && s.charAt(i) <= '9')
            {
                sb.append(s.charAt(i));
            }
        }
        int left = 0;
        int right = sb.length()-1;
        while(left < right)
        {
            if(sb.charAt(left) != sb.charAt(right))
            {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}