class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
     
        int row = 0;
        int col = matrix[0].length-1;
        int rows = matrix.length-1;
      

        if(matrix.length == 0 && matrix[0].length == 0){
            return false;
        }

        while(row <= rows && col >= 0){
            if(matrix[row][col] == target){
                return true;
            }
            if(matrix[row][col] < target){
                row++;
            }
            else{
                col--;
            }
        }
        return false;
    }
}