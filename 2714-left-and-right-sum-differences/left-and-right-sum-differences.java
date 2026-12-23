class Solution {
    public int[] leftRightDifference(int[] nums) {
        int n=nums.length;
        int[] ls=new int[n];
        int[] rs=new int[n];
        int[] ans=new int[n];
        int sum=0;
        int id=1;
        for(int i=0;i<n-1;i++){
            sum+=nums[i];
            System.out.println("ls: "+i+" sum: "+sum+" id: "+id);
            ls[id++]=sum;
        }
        int sum1=0;
        int idx=n-2;
        for(int i=n-1;i>0;i--){
            sum1+=nums[i];
            System.out.println("rs: "+i+" sum: "+sum1+" idx: "+idx);
            rs[idx--]=sum1;
        }
        for(int i=0;i<n;i++){
            ans[i]=Math.abs(ls[i]-rs[i]);
            System.out.println("lsabs: "+ls[i]+" rsabs: "+rs[i]);
            System.out.println("i: "+i+" ans: "+ans[i]);
        }
        return ans;
    }
}