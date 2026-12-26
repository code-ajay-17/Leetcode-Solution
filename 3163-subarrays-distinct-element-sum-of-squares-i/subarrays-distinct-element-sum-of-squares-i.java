class Solution {
    public int sumCounts(List<Integer> nums) {
        int sum=0;
        int n=nums.size();
        for(int i=0;i<n;i++){
            boolean[] visited=new boolean[101];
            int count=0;
            for(int j=i;j<n;j++){
                int ele=nums.get(j);
                if(!visited[ele]){
                    visited[ele]=true;
                    count++;
                }
                sum+=count*count;
            }
        }
        return sum;
    }
}
