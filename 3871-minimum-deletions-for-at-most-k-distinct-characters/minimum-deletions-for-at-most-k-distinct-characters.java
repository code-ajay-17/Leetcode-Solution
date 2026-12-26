class Solution {
    public int minDeletion(String s,int k) {
        int[] freq=new int[26];
        for(char c:s.toCharArray()){
            freq[c-'a']++;
        }
        int distinct=0;
        for(int i:freq){
            if(i>0) distinct++;
        }
        int count=0;
        while(distinct>k){
            int min=Integer.MAX_VALUE;
            int index=-1;
            for(int i=0;i<26;i++){
                if(freq[i]>0 && freq[i]<min){
                    min=freq[i];
                    index=i;
                }
            }
            count+=min;
            freq[index]=0;
            distinct--;
        }
        return count;
    }
}
