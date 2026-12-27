class Solution {
    public int maxArea(int[] height) {
        int n= height.length;
        int lp=0;
        int rp=n-1;
        int maxwater =0;
        while(lp<rp){
            int width = rp-lp;
            int minheight = Math.min(height[lp], height[rp]);
            int area = width*minheight;
            maxwater = Math.max(area,maxwater);
            if(height[lp]>height[rp]){
                rp--;
            }else{
                lp++;
            }
        }
        return maxwater;
    }
    
}