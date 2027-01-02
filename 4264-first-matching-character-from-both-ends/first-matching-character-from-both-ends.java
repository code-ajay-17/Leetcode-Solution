class Solution {
    public int firstMatchingIndex(String s) {
        int le=0;
        int r=s.length()-1;
        while(le<=r){
            if(s.charAt(le)==s.charAt(r)) return le;
            le++;
            r--;
        }
        return -1;
    }
}