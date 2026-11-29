class Solution {
    public int findClosestNumber(int[] nums) {
        int ans=Integer.MAX_VALUE;
        for(int X:nums){
            if(Math.abs(X)<=Math.abs(ans)) ans=X;
        }
        for(int X:nums){
            if(Math.abs(ans)==X) ans=X;
        }
        return ans;
    }
}