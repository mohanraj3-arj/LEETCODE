class Solution {
    public String removeOuterParentheses(String s){

        //************** Brute force approach *************** */


        // String result = "";
        // Stack<Integer> st = new Stack<>();

        // for(int i = 0; i < s.length(); i++){
        //     if(s.charAt(i) == '('){
        //         st.push(i);
        //     }
        //     else{
        //       int start =  st.peek();
        //       st.pop();
        //        if(st.isEmpty()){
        //         result+=s.substring(start+1, i);
        //     }
        //     }
           
        // }

        // return result;


        // ********** Optimal Approach *************

        StringBuilder st = new StringBuilder();

        int count=0;

        for(char che : s.toCharArray()){
            if(che == '('){
                if(count > 0){
                    st.append(che);
                }
                count++;
               
            }
            else if(che == ')'){
                count--;
                if(count > 0){
                    st.append(che);
                }
            }
        }
        return st.toString();










    }
}