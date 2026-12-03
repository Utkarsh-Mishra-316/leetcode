class Solution {
    public String removeStars(String s) {
//         Stack<Character> st=new Stack<>();
//         st.push(s.charAt(0));
//    for(int i=1;i<s.length();i++){
//     if(s.charAt(i)=='*'){
//         st.pop();
//     }
//     else{
//         st.push(s.charAt(i));
//     }
//   }
//   StringBuilder sb=new StringBuilder();
//   while(!st.isEmpty()){
//     char ch=st.pop();
//     sb.append(ch);
//   }
//   sb.reverse();
//   return new String(sb);
StringBuilder sb=new StringBuilder();
for(int i=0;i<s.length();i++){
    if(sb.length()>0 && s.charAt(i)=='*'){
        sb.deleteCharAt(sb.length()-1);
    }
    else{
        sb.append(s.charAt(i));
    }
}
return new String(sb);
    }
}