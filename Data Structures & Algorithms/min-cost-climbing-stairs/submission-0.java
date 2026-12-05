class Solution {

    /*
    We will do a dynamic programming. Keep an array for DP.
    Start from the last and choose which path gives minimum cost
    */
    public int minCostClimbingStairs(int[] cost) {
        if(cost.length==1)
            return cost[0];
        int[] dp = new int[cost.length];
        
        dp[dp.length-1] = cost[cost.length-1];
        dp[dp.length-2] = cost[cost.length-2];
        
        for(int i=dp.length-3; i>=0; i--)
            dp[i] = cost[i] + Math.min(dp[i+1], dp[i+2]);

        return Math.min(dp[0], dp[1]);


        
    }
}
