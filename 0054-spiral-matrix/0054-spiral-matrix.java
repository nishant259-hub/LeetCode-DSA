class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        int startrow = 0;
        int endrow = matrix.length-1;
        int startcol = 0;
        int endcol = matrix[0].length-1;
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