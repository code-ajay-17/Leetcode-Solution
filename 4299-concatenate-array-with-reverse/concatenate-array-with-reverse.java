class Solution {
    public int[] concatWithReverse(int[] nums) {
        int len=nums.length;
        int dlen=nums.length*2;
        int ans[]=new int[dlen];
        int idx=0;
        for(int i:nums){
            ans[idx++]=i;
        }
        for(int i=dlen-1;i>=len;i--){
            ans[idx++]=nums[i-len];
        }
        return ans;
    }
}