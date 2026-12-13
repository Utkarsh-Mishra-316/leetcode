class Solution {
    char change(char c,int a){
        int b=(int)c;
        return (char) (b+a);
    }
    public String replaceDigits(String s) {
        int a=0;
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<s.length();i+=2){
            char c=s.charAt(i);
            sb.append(c);
            if(i+1<s.length()){
                            char b=s.charAt(i+1);
                             a=a*10+(b-'0');
                             sb.append(change(c,a));
                             

                            
            }
 a=0;
        }
        return sb.toString();
    }
}