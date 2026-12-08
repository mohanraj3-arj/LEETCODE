class Solution {
    public String removeOuterParentheses(String s) {

        // String result="";
        // Stack<Integer> st = new Stack<>();

        // for(int i = 0; i < s.length(); i++){

        //     if(s.charAt(i) == '('){
        //         st.push(i);
                
        //     }
        //     else{
        //         int start = st.peek();
        //         st.pop();

        //         if(st.empty()){
        //             result += s.substring(start+1, i);
        //         }

        //     }
        // }

        // return result;

        //**** Brute Force Approach **** */
        StringBuilder st = new StringBuilder();

        int valid = 0;

        for(int i = 0; i < s.length(); i++){

            if(s.charAt(i) == '('){
                if(valid > 0){
                    st.append(s.charAt(i));

                }
                valid++;
            }
            else{
                valid--;
                if(valid > 0){
                    st.append(s.charAt(i));
                }
            }
        }
        return st.toString();








    }
}