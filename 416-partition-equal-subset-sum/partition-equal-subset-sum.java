class Solution {
    public boolean f(int ind ,int target , int[] nums, Boolean[][] dp){
        if(target == 0) return true;
        if(ind == 0) return (nums[0]==target);
        if(dp[ind][target] != null)return dp[ind][target];
        boolean not_pick  = f(ind-1,target,nums,dp);
        boolean pick = false;
        if(nums[ind]<=target) pick = f(ind-1,target - nums[ind],nums,dp);
        return dp[ind][target] = pick|not_pick;
    }
    public boolean canPartition(int[] nums) {
        int sum = 0;
        for(int i =0 ;i<nums.length;i++) sum+=nums[i];
        if(sum%2 != 0) return false;
        int target = sum/2;
        Boolean[][] dp = new Boolean[nums.length][target+1];
        return f(nums.length-1,target,nums,dp);
        
    }
}