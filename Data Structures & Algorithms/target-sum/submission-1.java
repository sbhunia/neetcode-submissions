class Solution {
    List<Map<Integer, Integer>> memo;
    public int findTargetSumWays(int[] nums, int target) {
        memo = new ArrayList<>();;
        for(int i=0; i< nums.length; i++)
            memo.add(new HashMap<>());
        return targetSum(nums, 0, target);
    }
    int targetSum(int[] nums, int i, int target){
        if(i== nums.length){
            if(target==0)
                return 1;
            else
                return 0;
        }
        if(memo.get(i).containsKey(target))
            return memo.get(i).get(target);
        memo.get(i).put( target,  targetSum(nums, i+1, target-nums[i])
            + targetSum(nums, i+1, target+nums[i]) );
        return memo.get(i).get(target);
    }
}
