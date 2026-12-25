class Solution {
    public int alternateDigitSum(int n) {
        int sum1=0;
        int sum2=0;
        String[] arr=String.valueOf(n).split("");
        for(int i=0;i<arr.length;i++){
            int digit=Integer.parseInt(arr[i]);
            if(i%2!=0){
                sum1+=digit*(-1);
            }
            else{
                sum2+=digit;
            }
        }
        return sum1+sum2;
    }
}