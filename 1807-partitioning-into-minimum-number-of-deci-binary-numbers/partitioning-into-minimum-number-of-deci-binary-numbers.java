class Solution {
    public int minPartitions(String n) {
        int l=n.length();
        char[] arr=n.toCharArray();
        int max=arr[0]-'0';
        for(int i=1;i<l;i++){
            if(max<(arr[i]-'0')) max=(arr[i]-'0');
        }
        return max;
    }
}