class Solution {
    public int maxDepth(String s) {
        int depth = 0;
        int deepest = 0;

        for(int i = 0; i < s.length(); i++){
            if(s.charAt(i) == '('){
                depth++;
            }
            else if(s.charAt(i) == ')'){
                depth--;
            }
            if(depth > deepest){
                deepest = depth;
            }


        }
        return deepest;
    }
}