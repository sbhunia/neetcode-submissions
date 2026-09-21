class Solution {

    /*
    Let's take branch and bound with memoization
    */

    int[] coins;
    Map<Integer,Integer> dp = new HashMap<>();
    public int coinChange(int[] coins, int amount) {
        this.coins=coins;
        return bnb(amount);
    }
    int bnb(int amount){
        if(amount <0)
            return -1;
        else if(amount ==0)
            return 0;
        if(dp.containsKey(amount))
            return dp.get(amount);
        int minCount = Integer.MAX_VALUE;
        for(int c : coins){
            int coinCount = bnb(amount-c);
            if(coinCount<0) // invalid case discard it
                continue;
            minCount = Math.min(minCount, 1+coinCount);
        }
        if(minCount == Integer.MAX_VALUE)
            minCount = -1; // invalid possibility
        dp.put(amount,minCount);
        return minCount;
    }
}
