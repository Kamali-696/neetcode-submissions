class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int m = matrix.length; //3
        int n = matrix[0].length; //3

        int top = 0; 
        int bottom = m-1;

        while(top<=bottom){
            int target_row = top+(bottom-top)/2;
            if(bottom<0) return false;
            if(matrix[target_row][0]==target){
                return true;
            }
            else if(matrix[target_row][0]<target){
                top = target_row+1;
            }
            else{
                bottom = target_row-1;
            }
        }

        int left = 0;
        int right = n-1;

        while(left<=right){
            int target_col = left+(right-left)/2;
            if(bottom<0) return false;
            if(matrix[bottom][target_col] == target){
                return true;
            }
            else if(matrix[bottom][target_col]<target){
                left = target_col+1;
            }
            else{
                right = target_col-1;
            }
        }

        return false;
    }
}
