class Solution {
    public int differenceOfSum(int[] nums) {
        int n=nums.length;
        int sum=0;
        int dsum=0;
        for(int i=0;i<n;i++){
            sum+=nums[i];
            while(nums[i]>0){
                int dig=nums[i]%10;
                dsum+=dig;
                nums[i]/=10;
            }
        }
        int ans=Math.abs(sum-dsum);
        return ans;
    }
}