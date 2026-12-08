class Solution {
    public int minimumAverageDifference(int[] nums) {
     int n=nums.length;
     long sum=0;
     for(int i=0;i<n;i++){
        sum+=nums[i];
     }   
     long left=0;
     long right=0;
     int ind=0;
     long min=Long.MAX_VALUE;
     for(int i=0;i<n;i++){
        left+=nums[i];
        right=sum-left;
        long la=left/(i+1);
        int rem=n-i-1;
        long ra=(rem == 0) ? 0 : (right / rem);
        long ans=Math.abs(la-ra);
        if(ans<min){
            min=ans;
            ind=i;
        }
     }
     return ind;
    }
}