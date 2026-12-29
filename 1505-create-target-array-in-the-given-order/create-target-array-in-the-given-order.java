class Solution {
    public int[] createTargetArray(int[] nums, int[] index) {
        ArrayList<Integer> al=new ArrayList<>();
        int n=nums.length;
        for(int i=0;i<n;i++){
            al.add(index[i],nums[i]);
        }
        int[] arr=new int[n];
        int idx=0;
        for(int i:al){
            arr[idx++]=i;
        }
        return arr;
    }
}