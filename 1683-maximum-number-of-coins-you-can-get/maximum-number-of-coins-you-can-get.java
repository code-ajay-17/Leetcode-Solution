class Solution {
    public int maxCoins(int[] piles) {
        Arrays.sort(piles);
        int i=piles.length-2;
        int sum=0;
        for(int j=0;j<piles.length/3;j++){
            sum+=piles[i];
            i-=2;
        }
        return sum;
    }
}