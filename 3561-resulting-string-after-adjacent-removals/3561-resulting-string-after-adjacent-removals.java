class Solution {
    public String resultingString(String s) {
        Stack<Character> st=new Stack<>();
         for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);

             if(!st.isEmpty()){
                int diff=Math.abs(st.peek()-ch);
                if(diff==1 || diff==25){
                    st.pop();
                }else{
                    st.push(ch);
                }
             }
            else{
                st.push( ch);
            
        }}
        StringBuilder sb=new StringBuilder();
       while(!st.isEmpty()){
            sb.append(st.pop());
        }
    return sb.reverse().toString();
    }
}