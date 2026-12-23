class Solution {
    public int myAtoi(String s) {
        int sign = 1;
        int i = 0;
        long num = 0;

       String q = s.trim();
        if(q.isEmpty()){
            return 0;
        }

        if(q.charAt(i) == '-' || q.charAt(i) == '+'){
            if(q.charAt(i) == '-'){
                sign = -1;
            }
            i++;
        }

        while(i < q.length() && Character.isDigit(q.charAt(i))){
            num = num * 10 + (q.charAt(i) - '0');
            if(num * sign > Integer.MAX_VALUE){
                return Integer.MAX_VALUE;
            }
            if(num * sign < Integer.MIN_VALUE){
                return Integer.MIN_VALUE;
            }
            i++;
        }
        return (int) (num * sign);
    }
}