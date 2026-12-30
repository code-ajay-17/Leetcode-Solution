class Solution {
    public int countPartitions(int[] nums) {
        int count=0;
        int totsum=0;
        for(int i:nums) totsum+=i;
        int ls=0;
        int rs=0;
        for(int i=0;i<nums.length-1;i++){
            ls+=nums[i];
            rs=totsum-ls;
            if((ls-rs)%2==0) count++;
        }
        return count;
    }
}