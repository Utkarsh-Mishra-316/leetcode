class Solution {
    boolean vowel(char s){
         return s=='a'|| s=='e' || s=='i'|| s=='o' || s=='u';

    }
    public int countVowelSubstrings(String word) {
        int cnt=0;
        for(int i=0;i<word.length();i++){
            Set<Character> set=new HashSet<>();
            for(int j=i;j<word.length();j++){
                            char c=word.charAt(j);

                if(!vowel(c)){
                    break;
                }
            
            set.add(c);
            if(set.size()==5){
  cnt++;
            }
            }
             
        }
        return cnt;
    }
}