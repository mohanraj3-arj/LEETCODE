class Solution {
    public int maxDepth(String s) {
        
        int deep = 0;
        int deepest = 0;
        Stack<Integer> st = new Stack<>();

        for(int i = 0; i < s.length(); i++){


            if(s.charAt(i) == '('){
                st.push(i);

                deep++;
            }
            else if(s.charAt(i) == ')'){
                st.pop();
                deep--;
            }

            if(deep > deepest){
                deepest = deep;
            }
        }
        return deepest;
    }
}