class Solution {
    public int findCenter(int[][] edges) {
        // Star graph mein center node har edge mein common hota hai,
        // isliye sirf pehle do edges check karna kaafi hai.
        int a = edges[0][0];
        int b = edges[0][1];
        
        if (a == edges[1][0] || a == edges[1][1]) {
            return a;
        }
        return b;
    }
}