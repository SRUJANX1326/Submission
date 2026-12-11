class Solution {
    public int hammingDistance(int x, int y) {
        int temp=x^y;
        String ans=Integer.toString(temp,2);
        int count=0;
        for(char X:ans.toCharArray()){
            if(X=='1') count++;
        }
        return count;
        
    }
}