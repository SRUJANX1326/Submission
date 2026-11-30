class Solution {
    public int bitwiseComplement(int n) {
        String binary_n=Integer.toString(n,2);
        String ans="";
        for(char x : binary_n.toCharArray()){
            if(x=='0') ans+='1';
            else ans+='0';
        }
        return Integer.parseInt(ans,2);
    }
}