class Solution {
    public int[] pivotArray(int[] nums, int pivot) {
        int n=nums.length;
        int[] arr=new int[n];
        int less=0;
        int equal=0;
        int great=0;
        for(int x:nums){
            if(x<pivot) less++;
            else if(x==pivot) equal++;
            else great++;
        }
        int i=0;
        int j=less;
        int k=less+equal;
        for(int x:nums){
            if(x<pivot) arr[i++]=x;
            else if(x==pivot) arr[j++]=x;
            else arr[k++]=x;
        }
        return arr;
    }
}