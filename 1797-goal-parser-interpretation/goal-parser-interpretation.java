class Solution {
    public String interpret(String command) {
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<command.length();i++){
            char ch1=command.charAt(i);
            if(ch1=='G'){
                sb.append('G');
            }
            else if(ch1=='('){
                char ch2=command.charAt(i+1);
                if(ch2==')'){
                    sb.append('o');
                    i++;
                }
                else{
                    sb.append("al");
                    i+=3;
                }
            }
        }
        return sb.toString();
    }
}
