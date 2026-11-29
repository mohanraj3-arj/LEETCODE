class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        // int n = matrix.length-1; // row
        // int m = matrix[0].length - 1; // column
       
        // for(int i = 0; i <= n; i++){
        //     if(matrix[i][matrix.length-1] > target){
        //         return Searching(matrix, i, target);
                
        //     }
        // }
        // return false;

        int left = 0;
        int right = matrix.length-1;
        int lastval = matrix[0].length-1;
        int row = 0;
        while(left <= right){
            int mid = left + (right - left) / 2;

            if(matrix[mid][lastval] == target){
                return true;
            }
            if(matrix[mid][lastval] > target){
                row = mid;
                right = mid-1;
            }
            if(matrix[mid][lastval] < target){
                left = mid+1;
            }
        }
        return Searching(matrix, row, target);
    }
    public boolean Searching(int[][] arr, int row, int target){
        int left = 0;
        int right = arr[0].length-1;

        while(left <= right){
            int mid = left + (right - left) / 2;
            if(arr[row][mid] == target){
                return true;
            }
            if(arr[row][mid] > target){
                right = mid-1;
            }
            if(arr[row][mid] < target){
                left = mid+1;
            }
        }
        return false;
    }
}