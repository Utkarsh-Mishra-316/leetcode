class Solution {
    boolean vowel(char c){
        return c=='a' || c=='e'|| c== 'i' || c=='o' || c=='u';
    }
    public int maxVowels(String s, int k) {
        int cnt=0;
        for(int i=0;i<k;i++){
           char c=s.charAt(i);
        if(vowel(c)){
            cnt++;
        } 
        }
        int max=cnt;
    for(int i=k;i<s.length();i++){
        char c=s.charAt(i-k);
        if(vowel(c)){
            cnt--;
        }
    char b=s.charAt(i);
        if(vowel(b)){
            cnt++;
        }
        if(max<cnt){
            max=cnt;
        }
    }
    return max;
    }
}