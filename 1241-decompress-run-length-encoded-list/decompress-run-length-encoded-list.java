class Solution {
    public int[] decompressRLElist(int[] nums) {
        int n=nums.length;
        List<Integer> arr=new ArrayList<>();
        for(int i=0;i<n;i+=2){
            int freq=nums[i];
            int val=nums[i+1];
            while(freq>0){
                arr.add(val);
                freq--;
            }
        }
        int ans[]=new int[arr.size()];
        int idx=0;
        for(int i:arr) ans[idx++]=i;
        return ans;
    }
}