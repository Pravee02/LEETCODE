class Solution {
    public String reverseVowels(String s) {
       // s = s.toLowerCase();
        char[] arr =s.toCharArray();
        int left = 0;
        int right = arr.length-1;


            while(left < right){
            while(arr[left] != 'a' && arr[left] != 'e' && arr[left] != 'i' && arr[left] != 'o' && arr[left] !='u' && left < right
            && arr[left] != 'A' && arr[left] != 'E' && arr[left] != 'I' && arr[left] != 'O' && arr[left] !='U')
            {
                left++;
            }
            while(arr[right] !='a' && arr[right] != 'e' && arr[right] != 'i' && arr[right] != 'o' && arr[right] !='u' && left < right
            && arr[right] != 'A' && arr[right] != 'E' && arr[right] != 'I' && arr[right] != 'O' && arr[right] !='U')
            {
                right --;
            }

            if (left < right){
                char temp = arr[left];
                arr[left] = arr[right];
                arr[right] = temp;
                left++;
                right--;
            }
                
            }
            String str = new String(arr);
            return str;
    } 
}
