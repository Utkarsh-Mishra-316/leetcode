class Solution {
    public int[] getAverages(int[] nums, int k) {
        int[] ans=new int [nums.length];
        Arrays.fill(ans,-1);
        long size=2L*k+1;
        if(size>nums.length){
            return ans;
        }

        long [] pre=new long[nums.length+1];
        for(int i=0;i<nums.length;i++){
            pre[i+1]=pre[i]+nums[i];
        }
        for(int i= k;i<nums.length-k;i++){
            long sum=pre[i+k+1]-pre[i-k];
            ans[i]=(int) (sum/size);
        }
        return ans;
    }
}