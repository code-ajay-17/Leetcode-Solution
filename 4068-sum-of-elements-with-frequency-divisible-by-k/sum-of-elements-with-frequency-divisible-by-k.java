class Solution {
    public int sumDivisibleByK(int[] nums, int k) {
        int[] freq=new int[101];
        int sum=0;
        for(int n:nums) freq[n]++;
        for(int i=1;i<=100;i++){
            if(freq[i]%k==0){
                sum+=i*freq[i];
            }
            
        }
        return sum;
    }
}