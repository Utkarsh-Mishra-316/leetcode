class Solution {
    public String reverseOnlyLetters(String s) {
        int left=0;
        char[] arr=s.toCharArray();
        int right=s.length()-1;
        while(left<right){
            int l = (int) arr[left];
            int r = (int) arr[right];
boolean le = (l >= 65 && l <= 90) || (l >= 97 && l <= 122);
            boolean re = (r >= 65 && r <= 90) || (r >= 97 && r <= 122);
 
 if(!le){
    left++;
 }
 else if(!re){
    right--;
 }
    else{ char temp=arr[left];
    arr[left]=arr[right];
    arr[right]=temp;

left++;
right--;}
        }
return new String(arr);
    }
}