class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int rows = matrix.length;
        int cols = matrix[0].length-1;
        int i = 0;
        int j=cols;
        while(i< rows && j >=0){
           if(matrix[i][j] > target){
              j--;
           }else if(matrix[i][j] < target){
              i++;
           }else{
             return true;
           }
        }
       return false; 
    }
}