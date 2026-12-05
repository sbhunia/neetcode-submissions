class Solution {
    int nums[];
    Map<Integer, Integer> dp;
    public int combinationSum4(int[] nums, int target) {
        this.nums=nums;
        dp = new HashMap<>();
        dp.put(0,1);
        return dfs(target);
    }
    int dfs( int target){
        if(target<0)
            return 0;
        if(dp.containsKey(target))
            return dp.get(target);
        int count = 0;
        for(int n: nums)
            count+=dfs(target -n);
        dp.put(target, count);
        return count;
    }
}