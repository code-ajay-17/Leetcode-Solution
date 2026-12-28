class Solution {
    public int maxWidthOfVerticalArea(int[][] points) {
        int m=points.length;
        int[] arr=new int[m];
        for(int i=0;i<m;i++){
            arr[i]=points[i][0];
        }
        Arrays.sort(arr);
        int[] ar=new int[m];
        for(int i=0;i<m-1;i++){
            ar[i]=Math.abs(arr[i]-arr[i+1]);
        }
        int max=ar[0];
        for(int i=1;i<m;i++){
            if(ar[i]>max) max=ar[i];
        }
        return max;
    }
}