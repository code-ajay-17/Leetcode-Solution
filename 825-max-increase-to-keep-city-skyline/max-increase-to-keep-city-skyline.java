class Solution {
    public int maxIncreaseKeepingSkyline(int[][] grid) {
        int m=grid.length;
        int n=grid[0].length;
        int[] maxrow=new int[m];
        int[] maxcol=new int[n];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                maxrow[i]=Math.max(maxrow[i],grid[i][j]);
                maxcol[j]=Math.max(maxcol[j],grid[i][j]);    
            }
        }
        int sum=0;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                int min=Math.min(maxrow[i],maxcol[j]);
                sum+=min-grid[i][j];    
            }
        }
        return sum;
    }
}