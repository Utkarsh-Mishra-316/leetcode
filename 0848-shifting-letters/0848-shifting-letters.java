class Solution {
    public String shiftingLetters(String s, int[] shifts) {
        char [] arr=s.toCharArray();
        long ts=0L;
        int n=s.length();
        for(int i=n-1;i>=0;i--){
            ts=(ts+shifts[i])%26;
            int offset=arr[i]-'a';
            arr[i]=(char)('a'+(ts+offset)%26);
        }
        return new String(arr);
    }
}