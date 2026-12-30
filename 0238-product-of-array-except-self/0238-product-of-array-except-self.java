class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length-1;
        int right = 1;
        int left = 1;
        int[] answer = new int[n+1];
        for(int k =0; k<=n; k++){
            answer[k] = left;
            left = left * nums[k];
        }
        for(int l=n; l>=0; l--){
            answer[l] = answer[l] * right;
            right = right*nums[l];
        }
        return answer;
    }
}