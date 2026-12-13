class Solution {
    public String replaceDigits(String s) {
        String ans="";
        for(int i=0;i<s.length();i++){
            if(i%2==0) ans+=s.charAt(i);
            else{
                char temp=(char)((int)s.charAt(i-1)+(int)Character.getNumericValue(s.charAt(i)));
                ans+=temp;
            }
        }
        return ans;
    }
}