class Solution {
    public int equalPairs(int[][] grid) {
        int n=grid.length;
        int cnt=0;
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                boolean ans=true;
                for(int k=0;k<n;k++){
                    if(grid[i][k]!=grid[k][j]){
                        ans=false;
                        break;
                    }
                }
                if(ans){
                    cnt++;
                }
            }
        }
        return cnt;
    }
}