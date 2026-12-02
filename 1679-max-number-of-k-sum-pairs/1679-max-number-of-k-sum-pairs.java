class Solution {
    public int maxOperations(int[] nums, int k) {
        Arrays.sort(nums);
        int cnt=0;
        int l=0;
        int r=nums.length-1;
        

        while(l<r){
            int c=nums[r]+nums[l];
            if(c==k){
                cnt++;
               
            l++;
           
            r--;
               
            }
            else if(c<k){
                l++;
            } 
            else if(c>k){
                r--;
            }
        }
        return cnt;
    }
}