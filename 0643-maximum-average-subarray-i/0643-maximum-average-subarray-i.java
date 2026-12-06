class Solution {
    public double findMaxAverage(int[] nums, int k) {
        double avg=0;
        for(int i=0;i<k;i++){
            avg+=nums[i];
        }

        int j=0;
     double max=avg;
for(int i=k;i<nums.length;i++){
    avg+=nums[i];
    avg-=nums[j++];
    max=Math.max(max,avg);
}     
return max/k;
    }
}