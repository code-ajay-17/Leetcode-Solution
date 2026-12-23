class Solution {
    public int[] getSneakyNumbers(int[] nums) {
        Arrays.sort(nums);
        int n=nums.length;
        int ans[]=new int[2];
        int idx=0;
        for(int i=0;i<n-1;i++){
            if(nums[i]==nums[i+1]){
                ans[idx++]=nums[i];
            }
        }
        return ans;
    }
}