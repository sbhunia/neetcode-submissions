class Solution {
    int[] prices;
    int dp[][];
    public int maxProfit(int[] prices) {
        this.prices=prices;
        dp=new int[prices.length][2];
        for(int i=0; i<prices.length; i++){
            dp[i][0] = dp[i][1] = -1;
        }
        return maxProfit(0, 1);
    }
    
    int maxProfit(int i, int canBuy){
        if(i>=prices.length)
            return 0;
        if (dp[i][canBuy]!=-1) // already calculated
            return dp[i][canBuy];
        //int profit;
        if(canBuy==1){ // that means I can buy on this day
            dp[i][canBuy] = Math.max( 
                maxProfit(i+1, 0)-prices[i], 
                maxProfit(i+1, 1)
            );
        } else{ // already bought. So, need to sale
            dp[i][canBuy] = Math.max(
                maxProfit(i+2, 1) + prices[i],// sale today and jump two days
                maxProfit(i+1, 0) // don't sale, continut
            );
        }
        return dp[i][canBuy];
    }
}
