class Solution {
    public String decodeString(String s) {
        Stack<Character> s1=new Stack<>();
        Stack<Integer>s2=new Stack<>();
         StringBuilder sb=new StringBuilder();
         int k=0;
        for(int i=0;i<s.length();i++){
 char ch=s.charAt(i);
 if(Character.isDigit(ch)){
k = k * 10 + (ch - '0'); }
 else if(ch=='['){
    
    s1.push(ch);
    s2.push(k);
    k=0;
 }
 else if(ch==']'){
        StringBuilder temp = new StringBuilder();

    while (!s1.isEmpty() && s1.peek() != '[') {
                    temp.append(s1.pop());
                }
  s1.pop();
  temp.reverse();
  int a = s2.pop();
                for (int j = 0; j < a; j++) {
                    for (int m = 0; m < temp.length(); m++) {
                        s1.push(temp.charAt(m));
                    }
                }
 }
 else
 {
s1.push(ch);
 }}
while (!s1.isEmpty()) {
            sb.append(s1.pop());
        }
        return sb.reverse().toString();
    
}}