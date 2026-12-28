class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        int low = 0;
        int high = (rows * cols)-1;

        while(low<=high){
           int mid = (low + high)/2;
           int x = mid/cols;
           int y = mid % cols;
           if (matrix[x][y] > target){
              high = mid -1; 
           }else if(matrix[x][y]< target){
              low = mid +1;
           }else{
             return true;
           }
        }
        return false;
    }
}