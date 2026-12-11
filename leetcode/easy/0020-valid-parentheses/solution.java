class Solution {
    public boolean isValid(String s) {
        char[] stack = new char[s.length()];
        int top = -1;
        boolean result = false;
        for(int i = 0; i < s.length() ; i++)
        {
            char ch = s.charAt(i);
            if(ch == '(' || ch == '[' || ch == '{' )
            {
                top++;
                stack[top] = ch;
                continue;
            }
            if((ch == ')' || ch == '}' || ch == ']' ) && (top == -1))
            {
                return false;
                
            }

            if((ch == ')' && stack[top] == '(')
                || (ch == ']'  && stack[top] == '[')
                || (ch == '}' && stack[top] == '{'))
            {
                top--;
            }
            else
            {
                result = false;
                break;
            }
        }
        if(top == -1)
        {
            result = true;
        }
        return result;
    }
}


