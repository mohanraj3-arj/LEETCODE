class Solution {
    public List<String> generateParenthesis(int n) {
        
        ArrayList<String> list = new ArrayList<>();
        
       solveit(n, list, 0, 0, "");
       return list;
    }
    public void solveit(int n, List<String> list, int open, int close, String temp){
        if(temp.length() == n * 2){
            list.add(temp);
            return;
        }

        if(open < n){
            solveit(n, list, open+1, close, temp+'(');
            
        }
        if(close < n && close < open){
            solveit(n, list, open, close+1, temp+')');
        }
    }
}