class Solution {
    public int maxProfit(int[] prices) {
        int totProfit = 0;
        int buy = prices[0];
        for(int i=1; i<prices.length; i++){
            int profit = prices[i]-buy;
            if(profit>0)
                totProfit+=profit;
            buy=prices[i];
        }
        return totProfit;
    }
}