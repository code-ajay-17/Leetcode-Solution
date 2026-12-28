class Solution {
    public int maxConsecutive(int bottom, int top, int[] special) {
        Arrays.sort(special);
        int max=special[0]-bottom;
        int n=special.length;
        for(int i=1;i<n;i++){
            int diff=special[i]-special[i-1]-1;
            max=Math.max(max,diff);
        }
        max=Math.max(max,top-special[n-1]);
        return max;
    }
}