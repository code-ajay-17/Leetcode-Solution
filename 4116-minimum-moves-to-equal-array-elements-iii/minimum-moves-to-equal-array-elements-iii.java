class Solution {
    public int minMoves(int[] nums) {
        int max=nums[0];
        int count=0;
        for(int i:nums){
            if(i>max) max=i;
        }
        for(int i:nums){
            while(i!=max){
                i+=1;
                count++;
            }
        }
        return count; 
    }
}