class Solution {
    public String reversePrefix(String word, char ch) {
        char[] arr=word.toCharArray();
        int n=-1;
        char[] ans=new char[word.length()];
        int idx=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==ch){
                n=i;
                break;
            }
        }
        for(int i=n;i>=0;i--){
            ans[idx++]=arr[i];
        }
        for(int i=n+1;i<arr.length;i++){
            ans[idx++]=arr[i];
        }
        return new String(ans);
    }
}