class Solution {
    public int romanToInt(String s) {
        // int total = 0;

        // HashMap<Character, Integer> map = new HashMap<>();
        // map.put('I', 1);
        // map.put('V', 5);
        // map.put('X', 10);
        // map.put('L', 50);
        // map.put('C', 100);
        // map.put('D', 500);
        // map.put('M', 1000);

        // for(int i = 0; i < s.length()-1; i++){

        //     int currentNum = map.get(s.charAt(i));
        //     int nextNum = map.get(s.charAt(i+1));

        //     if(currentNum < nextNum){
        //         total -= currentNum;
        //     }
        //     else{
        //         total += currentNum;
        //     }

        // }
        // total += map.get(s.charAt(s.length()-1));
        // return total;

        //************** Optimal Approach ****************** */

        int total = 0;

        for(int i = 0; i < s.length(); i++){
            int currentVal = valueget(s.charAt(i));

            if(i+1 < s.length() && currentVal < valueget(s.charAt(i+1))){
                total -= currentVal;
            }
            else{
                total += currentVal;
            }
        }
        return total;
    }
    public int valueget(char che){
        switch(che){
            case 'I' : return 1;
            case 'V' : return 5;
            case 'X' : return 10;
            case 'L' : return 50;
            case 'C' : return 100;
            case 'D' : return 500;
            case 'M' : return 1000;
        }
        return 0;
    }
}