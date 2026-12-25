
class Solution {
    public String capitalizeTitle(String title) {
        String[] arr=title.split(" ");
        for(int j=0;j<arr.length;j++){
            char[] ch=arr[j].toCharArray();
            int n=ch.length;
            for(int i=0;i<n;i++){
                if(n<=2) ch[i]=Character.toLowerCase(ch[i]);
                else if(i==0) ch[i]=Character.toUpperCase(ch[i]);
                else ch[i]=Character.toLowerCase(ch[i]);
            }
            arr[j]=new String(ch);
        }
        return String.join(" ",arr);
    }
}
