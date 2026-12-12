class Solution {
    public String longestPalindrome(String s) {
        String result = "";
      
        if(s.length() <= 1){
            return s;
        }

        for(int i = 0; i < s.length(); i++){
           
             String even = pali(s, i, i);
             if(even.length() > result.length()){
                result = even;
             }

              String odd = pali(s, i, i+1);
           
            if(odd.length() > result.length()){
                result = odd;
            }
        }
        return result;
    }
    public String pali(String s, int i, int j){
        while(i >= 0 && j < s.length()){
            if(s.charAt(i) == s.charAt(j)){
                i--;
                j++;
            }
            else{
                break;
            }
        }
        return s.substring(i+1, j);
    }
}