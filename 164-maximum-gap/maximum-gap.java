class Solution {
    public int maximumGap(int[] nums) {
        Arrays.sort(nums);
        int n=nums.length;
        int arr[]=new int[n];
        for(int i=0;i<n-1;i++){
            if(n<2){ 
                return 0;
            }
            arr[i]=Math.abs(nums[i]-nums[i+1]);
        }
        int max=arr[0];
        for(int i:arr){
            if(i>max) max=i;
        }
        return max;
    }
}