class Solution {
    public int countConsistentStrings(String allowed, String[] words) {
        int count=0;
        for(String wd:words) {
            boolean valid=true;
            for(char ch:wd.toCharArray()) {
                if(allowed.indexOf(ch)==-1) {
                    valid=false;
                    break;
                }
            }
            if(valid) count++;
        }
        return count;
    }
}
