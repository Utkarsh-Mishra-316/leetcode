class Solution {
    public int[] distinctDifferenceArray(int[] nums) {
        int n=nums.length;
        int [] pre=new int[n];
        int [] suff=new int [n+1];
   
HashSet<Integer> set=new HashSet<>();
for(int i=0;i<n;i++){
    set.add(nums[i]);
  pre[i]=set.size();
}
set.clear();
for(int i=n-1;i>=0;i--){
set.add(nums[i]);
suff[i]=set.size();
}
 for(int i=0;i<n;i++){
    nums[i]=pre[i]-suff[i+1];
 }
 return nums;

    }
}