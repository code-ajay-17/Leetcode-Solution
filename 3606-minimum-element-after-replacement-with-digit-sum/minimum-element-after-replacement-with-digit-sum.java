class Solution {
    public int minElement(int[] nums) {
        int n=nums.length;
        int arr[]=new int[n];
        int idx=0;
        for(int i:nums){
            int dig=0;
            int sum=0;
            while(i>0){
                dig=i%10;
                sum+=dig;
                i/=10;
            }
            arr[idx++]=sum;
        }
        int min=arr[0];
        for(int i:arr){
            if(i<min) min=i;
        }
        return min;
    }
}