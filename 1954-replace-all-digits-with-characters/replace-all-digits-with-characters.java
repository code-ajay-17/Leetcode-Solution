class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            int n=ch-'0';
            if(n>=0 && n<=9){
                ch=(char)(s.charAt(i-1)+n);
            }
            sb.append(ch);
        }
        return sb.toString();
    }
}