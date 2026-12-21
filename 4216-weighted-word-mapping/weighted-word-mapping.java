class Solution {
    public String mapWordWeights(String[] words, int[] weights) {
        StringBuilder res=new StringBuilder();
        for(String wd:words){
            int sum=0;
            for(int i=0;i<wd.length();i++){
                char ch=wd.charAt(i);
                sum+=weights[ch-'a'];
            }
            int rem=sum%26;
            char mappedchar=(char)('z'-rem);
            res.append(mappedchar);
        }
        return res.toString();
    }
}