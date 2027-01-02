class Solution {
    public String firstPalindrome(String[] words) {
        for(String i:words){
            StringBuilder sb=new StringBuilder(i);
            String str=sb.reverse().toString();
            if(i.equals(str)){
                return i;
            }
        }
        return "";
    }
}