class Solution {
    public String truncateSentence(String s, int k) {
        String[] arr=s.split(" ");
        String res="";
        for(int i=0;i<k;i++){
            if(i>0) res+=" ";
            res+=arr[i];
        }
        return res;
    }
}