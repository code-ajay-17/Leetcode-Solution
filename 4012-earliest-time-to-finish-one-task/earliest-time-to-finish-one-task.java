class Solution {
    public int earliestTime(int[][] tasks) {
        int[] arr=new int[tasks.length];
        for(int i=0;i<tasks.length;i++){
            int sum=0;
            for(int j=0;j<tasks[0].length;j++){
                sum+=tasks[i][j];
            }
            arr[i]=sum;
        }
        Arrays.sort(arr);
        return arr[0];
    }
}