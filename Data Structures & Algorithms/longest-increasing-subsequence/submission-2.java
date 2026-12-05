class Solution {
    int[] dp, nums;
    public int lengthOfLIS(int[] nums) {
        this.nums=nums;
        dp = new int[nums.length];
        // for(int i =0; i< nums.length-1; i++)
        //     dp[i]=0;
        // dp[nums.length-1] = 1;
        // int max_length = 0;
        // for(int i=0; i< nums.length; i++)
        //     max_length = Math.max(max_length, dfs(i));
        int max_length=1;
        Arrays.fill(dp, 1);
        for(int i=0; i<dp.length; i++){
            for(int j=i+1; j<dp.length; j++){
                if(nums[i] < nums[j])
                    dp[j] = Math.max(dp[j], 1+dp[i]);
                    max_length = Math.max(max_length, dp[j]);
            }
        }
        return max_length;
    }
    
    int dfs(int i){
        if(dp[i]!=0) // i.e, it has been visited
            return dp[i];
        int maxLen=0;
        for(int j =i+1; j< nums.length; j++)
            if(nums[i] < nums[j])
                maxLen = Math.max(maxLen, dfs(j));
        dp[i] = 1+ maxLen;
        return dp[i];
    }    
}
