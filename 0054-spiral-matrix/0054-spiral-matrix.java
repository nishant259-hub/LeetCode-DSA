class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;
        int startrow = 0;
        int endrow = m-1;
        int startcol = 0;
        int endcol = n-1;
        List<Integer> result = new ArrayList<>();
        while(startrow<=endrow && startcol<=endcol){

        //top
          for(int i = startcol; i<=endcol; i++){
            result.add(matrix[startrow][i]);
          }
          startrow++;
        //right

          for(int j = startrow; j<=endrow; j++){
            result.add(matrix[j][endcol]);
          }
          endcol--;
        //bottm

        if(startrow<=endrow){
          for(int k = endcol; k>=startcol; k--){
            result.add(matrix[endrow][k]);
          }
          endrow--;
        }

        //left
        if(startcol <= endcol){
          for(int l = endrow; l>=startrow; l--){
             result.add(matrix[l][startcol]);
          }
          startcol++;
        }
        }
        return result;
    }
}