class Solution {
    public int minimumBuckets(String hamsters) {
        int n=hamsters.length();
        int cnt=0;
        for(int i=0;i<n;i++){
            if(hamsters.charAt(i)=='H'){
                if(i+1<n && hamsters.charAt(i+1)=='.'){
                    cnt++;
                    i+=2;
                }
                else if(i-1>=0 && hamsters.charAt(i-1)=='.'){
                    cnt++;
                }
                else{
                    return -1;
                }
            }
        }
        return cnt;
    }
}