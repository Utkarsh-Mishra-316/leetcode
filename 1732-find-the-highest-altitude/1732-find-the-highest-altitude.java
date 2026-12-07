class Solution {
    public int largestAltitude(int[] gain) {
  int n=gain.length;
        int [] pre=new int[n+1];
 pre[0]=0;
 int max=pre[0];
 int sum=0;
 for(int i=0;i<n;i++){
pre[i+1]=gain[i]+sum;
sum=pre[i+1];
if(pre[i+1]>max){
    max=pre[i+1];
}
 }
 return max ;
    }
}