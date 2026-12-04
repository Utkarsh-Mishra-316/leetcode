class Solution {
    public int firstMatchingIndex(String s) {
        int l=0;
        if(s.length()==1){
            return 0;
        }
        int r=s.length()-1;
        int n=s.length();
        while(l<r){
            if(s.charAt(l)==s.charAt(n-l-1)){
                return l;
            }
            l++;
        }
        return -1;
    }
}