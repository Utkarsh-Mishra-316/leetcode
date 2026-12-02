class Solution {
    public int numMatchingSubseq(String s, String[] words) {
        Map<String,Boolean> map=new HashMap<>();
        int cnt=0;
        for(String word:words){
            if(!map.containsKey(word)){
                map.put(word,subsequence(word,s));
            }
            if(map.get(word)){
                cnt++;
            }
        }
 return cnt;
    }

  public boolean subsequence(String word,String s){
    int i=0,j=0;
    while(i<word.length() && j<s.length()){
        if(word.charAt(i)==s.charAt(j)){
            i++;
           
        }
         j++;
    }
return i==word.length();
  }
}