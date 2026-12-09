class Solution {
    public int maxDepth(String s) {
        
        // int deep = 0;
        // int deepest = 0;
        // Stack<Integer> st = new Stack<>();

        // for(int i = 0; i < s.length(); i++){


        //     if(s.charAt(i) == '('){
        //         st.push(i);

        //         deep++;
        //     }
        //     else if(s.charAt(i) == ')'){
        //         st.pop();
        //         deep--;
        //     }

        //     if(deep > deepest){
        //         deepest = deep;
        //     }
        // }
        // return deepest;

        // *** Optimal Approach ***


        int depth = 0;
        int deepest = 0;

        for(char ch : s.toCharArray()){
            if(ch == '('){
                depth++;
            }
            else if(ch == ')'){
                depth--;
            }
            deepest = Math.max(deepest, depth);
        }
        return deepest;












    }
}