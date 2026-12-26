class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        List<List<Integer>> result = new ArrayList();
          Arrays.sort(nums);
          int n = nums.length;
        for(int i=0; i<n-3; i++){
            if(i>0 && nums[i] == nums[i-1]){continue;}
            for(int j=i+1; j<n-2; j++){
                 if(j>i+1 && nums[j] == nums[j-1]) {continue;}
              int p = n-1;
              int q = j+1;
            while(p>q){
                  long  targets = (long) nums[i] +nums[j]+  nums[p]+ nums[q];
                if(targets > target){
                   p--;
                }else if(targets<target) {
                   q++;
                }else{
                    result.add(Arrays.asList(nums[i], nums[j],nums[q],nums[p]));
                    q++;
                    p--;
                    while(q<p && nums[q] == nums[q-1]){
                        q++;
                    }
                    while(q<p && nums[p] == nums[p+1]){
                        p--;
                    }
                }
            }
            
        }
       
    }
     return result;
}
}