class Solution {
    public int reverseDegree(String s) {
        int sum=0;
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            int n=i+1;
            System.out.println(ch+" n:"+n);
            int rev='z'-ch+1;
            System.out.println("rev:"+rev);
            int prod=n*rev;
            System.out.println("prod:"+prod);
            sum+=prod;
            System.out.println("sum:"+sum);
        }
        return sum;
    }
}