class Solution {
    public int beautySum(String s) {
       
        int result = 0;
        for(int j = 0; j < s.length(); j++){
         int[] freq = new int[26];
        for(int i = j; i < s.length(); i++){
            char current = s.charAt(i);

            freq[current - 'a']++;
            result += findBeauty(freq);

        }
        }
       
        return result;
    }
    public int findBeauty(int[] freq){
        int Min = Integer.MAX_VALUE;
        int Max = Integer.MIN_VALUE;

        for(int i = 0; i < 26; i++){
            if(freq[i] > 0){
            Min = Math.min(Min, freq[i]);
            Max = Math.max(Max, freq[i]);
            }
        }
        return Max - Min;
    }
}