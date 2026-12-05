class Solution {
    int [] dp;
    int[][] envelopes;
    int maxEnv =1;
    public int maxEnvelopes(int[][] envelopes) {
        this.envelopes = envelopes;
        Arrays.sort(envelopes, (a, b)-> (a[0] - b[0]));
        dp = new int [envelopes.length];
        // Arrays.fill(dp, -1);
        // dp[envelopes.length-1] = 1;
        // for(int i=0; i< dp.length; i++)
        //     russianDoll(i);

        Arrays.fill(dp, 1);
        for(int i = dp.length-1; i>=0; i--){
            
            for(int j =i-1; j>=0; j--){
                if(envelopes[i][0] > envelopes[j][0]
                    && envelopes[i][1] > envelopes[j][1] ){
                        dp[j] = Math.max(dp[j] , 1+ dp[i]);
                        maxEnv = Math.max(maxEnv, dp[j]);
                    }
            }
        }
        return maxEnv;
    }
    // int russianDoll(int i){
    //     if(dp[i] != -1)
    //          return dp[i];
    //     dp[i] =1;
    //     for(int j=i+1; j<dp.length; j++){
    //         if(envelopes[i][0] < envelopes[j][0]
    //             && envelopes[i][1] < envelopes[j][1]){
    //                 dp[i] = Math.max(dp[i], 1+ russianDoll(j));
    //             }
    //     }
    //     maxEnv = Math.max(maxEnv, dp[i]);
    //     return dp[i];
    // }
}