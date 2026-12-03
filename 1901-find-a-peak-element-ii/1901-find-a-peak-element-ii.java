class Solution {
    public int[] findPeakGrid(int[][] mat) {
        // int row = mat.length;
        // int col = mat[0].length;

        // for(int i = 0; i < row; i++){
        //     for(int j = 0; j < col; j++){
        //         int up = -1;

        //         if(i > 0){
        //             up = mat[i-1][j];
        //         }
        //         int down = -1;
        //         if(i+1 < row){
        //             down = mat[i+1][j];
        //         }
        //         int left = -1;
        //         if(j > 0){
        //             left = mat[i][j-1];
        //         }
        //         int right = -1;
        //         if(j+1 < col){
        //             right = mat[i][j+1];
        //         }

        //         if(mat[i][j] > up && mat[i][j] > down && mat[i][j] > left && mat[i][j] > right){
        //             return new int[]{i, j};
        //         }
        //     }
           
        // }
        //  return new int[]{-1, -1};


        // *** Optimal Approach ***

        int row = mat.length;
        int col = mat[0].length;

        int left = 0;
        int right = row - 1;
     

        while(left < right){
            int mid = left + (right - left) / 2;

            int maxValCol = 0;

            for(int i = 1; i < col; i++){
                if(mat[mid][maxValCol] < mat[mid][i]){
                    maxValCol = i;
                }
            }
            
            if(mat[mid][maxValCol] > mat[mid+1][maxValCol]){
                right = mid;
            }
            else{
                left = mid+1;
            }
        }
        int maxvalcol = 0;
        for(int i = 1; i < col; i++){

            if(mat[left][i] > mat[left][maxvalcol]){
                maxvalcol = i;
            }

        }
        return new int[]{left, maxvalcol};








    }
}