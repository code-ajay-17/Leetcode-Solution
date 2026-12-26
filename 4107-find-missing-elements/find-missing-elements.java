class Solution {
    public List<Integer> findMissingElements(int[] nums) {
        List<Integer> list=new ArrayList<>();
        Arrays.sort(nums);
        int n=nums.length;
        int s=nums[0];
        int e=nums[n-1];
        for(int i=s;i<e;i++){
            boolean flag=false;
            for(int ele:nums){
                if(i==ele){
                    flag=true;
                    break;
                }
            }
            if(!flag) list.add(i);
        }
        return list;
    }
}