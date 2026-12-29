class Solution {
    public int mostWordsFound(String[] sentences) {
        int max=0;
        int n=sentences.length;
        for(int i=0;i<n;i++){
            String[] wrd=sentences[i].split(" ");
            int count=0;
            for(String j:wrd) count++;
            if(count>max) max=count;
        }
        return max;
    }
}