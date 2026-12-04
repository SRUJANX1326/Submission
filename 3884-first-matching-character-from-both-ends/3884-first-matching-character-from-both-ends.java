class Solution {
    public int firstMatchingIndex(String s) {
        int i=0;
        int n=s.length()-1;
        while(i<=n/2){
            if(s.charAt(i)==s.charAt(n-i)) return i;
            i++;
        } 
        return -1;
    }
}