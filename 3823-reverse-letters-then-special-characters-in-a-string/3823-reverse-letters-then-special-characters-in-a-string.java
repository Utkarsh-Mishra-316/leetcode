class Solution {
    char [] reverse(char []arr,int l,int r){
        char temp=arr[l];
        arr[l]=arr[r];
        arr[r]=temp;
        return arr;
    }
    public String reverseByType(String s) {
        char [] arr=s.toCharArray();
        int left=0;
        int right=s.length()-1;
        while(left<right){
             int l=(int) arr[left];
             int r=(int) arr[right];
             boolean isl= (l >= 97 && l <= 122) ;
             boolean isr=(r >= 97 && r <= 122);
               if(!isl){
                 left++;
                
               }
               else if(!isr){
             
                right--;
               }
               else{
                  reverse(arr,left,right);
                left++;
                right--;
               }
        }

          left=0;
          right=s.length()-1;
        while(left<right){
             int l=(int) arr[left];
             int r=(int) arr[right];
             boolean isle= (l < 97 || l > 122) ; 
             boolean isre=(r < 97 || r > 122);
               if(!isle){
                 left++;
                
               }
               else if(!isre){
             
                right--;
               }
               else{
                  reverse(arr,left,right);
                left++;
                right--;
               }
        }
        return new String(arr);
    }
}