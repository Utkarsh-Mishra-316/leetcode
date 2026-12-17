class Solution {
    public int[] relativeSortArray(int[] arr1, int[] arr2) {
      int pos=0;
      for(int i=0;i<arr2.length;i++){
        int target=arr2[i];
        for(int j=pos;j<arr1.length;j++){
            if(arr1[j]==target){
                
               if( j!=pos){
             
int temp=arr1[pos];
arr1[pos]=arr1[j];
arr1[j]=temp;
 
            }
            pos++;
        }}
      }  
    

    for(int i=pos;i<arr1.length-1;i++){
        int ind=i;
        for(int j=i+1;j<arr1.length;j++){
            if(arr1[j]<arr1[ind]){
                ind=j;
            }}
            if(ind!=i){
                int temp=arr1[i];
                arr1[i]=arr1[ind];
                arr1[ind]=temp;
            }
        }
        return arr1;
    }
}