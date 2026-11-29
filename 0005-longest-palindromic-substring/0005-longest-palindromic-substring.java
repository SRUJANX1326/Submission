class Solution {
    String one,two;
    int m,n;
    int[][] dp;
    public void dp_table(){
        m=one.length();
        n=two.length();
        dp=new int[m+1][n+1];
        for(int i=1;i<=m;i++){
            for(int j=1;j<=n;j++){
                if(one.charAt(i-1)==two.charAt(j-1)) dp[i][j]=dp[i-1][j-1]+1;
                else dp[i][j]=0;
            }
        }
    }
    public String findLCSubString(){
        int length=0;
        String ans="";
        for(int i=1;i<=m;i++){
            for(int j=1;j<=n;j++){
                if(dp[i][j]>length && one.substring(i-dp[i][j],i).equals(new StringBuilder(one.substring(i-dp[i][j],i)).reverse().toString())){
                    ans=one.substring(i-dp[i][j],i);
                    length=dp[i][j];
                }
            }
        }
        return ans;
    }
    public String longestPalindrome(String s) {
        one=s;
        two=new StringBuilder(s).reverse().toString();
        System.out.println(two);
        dp_table();
        return findLCSubString();
    }
}