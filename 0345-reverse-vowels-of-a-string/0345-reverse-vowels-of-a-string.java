class Solution {
     public  boolean vowel(char s){
        s=Character.toLowerCase(s);
        return s=='a' || s=='e'|| s=='i'|| s=='o'|| s=='u';
    }
    public String reverseVowels(String s) {
        char [] arr=s.toCharArray();
        int left=0;
        int right=s.length()-1;
        while(left<right){

            while(left<right && !vowel(arr[left])){
                left++;
            }
            while(left<right && !vowel(arr[right])){
                right--;
            }
            char temp=arr[left];
            arr[left]=arr[right];
            arr[right]=temp;
            left++;
            right--;

        }
        return new String(arr);
    }
}