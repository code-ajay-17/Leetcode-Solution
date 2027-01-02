class Solution {
    public int scoresSum(int[] nums) {
        int sum=0;
        for(int i:nums){
            int[] freq=new int[10];
            while(i>0){
                int dig=i%10;
                freq[dig]++;
                i/=10;
            }
            for(int j=0;j<10;j++){
                if(freq[j]>=2){
                    sum+=j*freq[j];
                }
            }
        }
        return sum;
    }
}