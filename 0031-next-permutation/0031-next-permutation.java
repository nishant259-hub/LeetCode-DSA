class Solution {
    private void swap(int[] nums, int i, int j){
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

    private void reverse(int[] nums, int start, int end){
        while(start<end){
            swap(nums,start,end);
            start++;
            end--;
        }
    }

    public void nextPermutation(int[] nums) {

        int x = nums.length-1;
        int y = -1;
        while(x>0){
            if(nums[x]>nums[x-1]){
                y = x-1;
                break;
            }
            x--;
        }
        if(y==-1){
            reverse(nums, 0, nums.length-1);
            return;
        }
        int k = nums.length-1;
            while(nums[y]>=nums[k]){
                k--;
            }
            swap(nums,y,k);
            reverse(nums, y+1, nums.length-1);
    }
}