class Solution {
    /*
    1 
    */
    Boolean [][] memo;
    public boolean canPartition(int[] nums) {
        int sum = 0;
        for(int n: nums)
            sum+=n;
        if(sum%2==1)
            return false;
        int target = sum/2;

        memo = new Boolean[nums.length][target+1];

        return targetSum(nums, 0, target);
    }

    boolean targetSum(int[] nums, int i, int target){
        if(target == 0)
            return true;
        if(i==nums.length || target<0)
            return false;
        
        if(memo[i][target] != null)
            return memo[i][target];
        
        memo[i][target] = targetSum(nums, i+1, target) 
            || targetSum(nums, i+1, target-nums[i]);
        return memo[i][target];
    }
}
