class Solution {
    public String removeOuterParentheses(String s) {

        String result="";
        Stack<Integer> st = new Stack<>();

        for(int i = 0; i < s.length(); i++){

            if(s.charAt(i) == '('){
                st.push(i);
                
            }
            else{
                int start = st.peek();
                st.pop();

                if(st.empty()){
                    result += s.substring(start+1, i);
                }

            }
        }

        return result;
    }
}