class Solution {
    public int missingNumber(int[] nums) {
        int range =nums.length;
        int sum=(range*(range+1))/2;
        int current_sum=0;
        for(int i =0;i<nums.length;i++){
           current_sum=current_sum+nums[i];
          
        }
         int ans=sum-current_sum;
        return ans;
    }
}