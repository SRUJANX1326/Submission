class Solution {
    public int findLengthOfLCIS(int[] nums) {
        int ans=0;
        int count=0;
        for(int i=1;i<nums.length;i++){
            if(nums[i]>nums[i-1]){
                count++;
                if(count>ans)
                    ans=count;
            }else{
                count=0;
            }
        }
        return ans+1;
    }
}