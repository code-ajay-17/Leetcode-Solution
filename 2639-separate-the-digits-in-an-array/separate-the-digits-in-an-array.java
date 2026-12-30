class Solution {
    public int[] separateDigits(int[] nums) {
        List<Integer> list=new ArrayList<>();
        for(int i:nums){
            int size=list.size();
            while(i>0){
                int dig=i%10;
                list.add(size,dig);
                i/=10;
            }
        }
        int n=list.size();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=list.get(i);
        } 
        return arr;
    }
}