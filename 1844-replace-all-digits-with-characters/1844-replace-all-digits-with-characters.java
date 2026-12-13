class Solution {
    public String replaceDigits(String s) {
        String a="";
        for(int i=0;i<s.length();i++){
            if(i%2==0){
                a+=s.charAt(i);
            }else{
                int num=s.charAt(i)-'0';
                char ch=(char)(s.charAt(i-1)+num);
                a+=ch;
            }
        }
        return a;
    }
}