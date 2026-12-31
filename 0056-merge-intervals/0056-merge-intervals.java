class Solution {
    public int[][] merge(int[][] intervals) {
    List<int[]> result = new ArrayList<>(); 
    int i = 0;
    Arrays.sort(intervals,(a,b) -> Integer.compare(a[0],b[0]));
    int [] current = intervals[0];
       while(i<intervals.length-1){
        if(current[1]>=intervals[i+1][0]){
          current[1] = Math.max(current[1], intervals[i+1][1]);   
        }else{
          result.add(current);
          current = intervals[i+1];
        }
        i++;
       }
       result.add(current);
      return result.toArray(new int[result.size()][]); 
    }

}