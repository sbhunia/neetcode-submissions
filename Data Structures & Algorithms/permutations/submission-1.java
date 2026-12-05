class Solution {
    List<List<Integer>> llist = new ArrayList<>();
    public List<List<Integer>> permute(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for(int n: nums)
            set.add(n);
        backtrack(set, new ArrayList<>());
        return llist;
        
    }
    void backtrack(Set<Integer> nums, List<Integer> path){
        if(nums.size()==1){
            List<Integer> list = new ArrayList<>(path);
            list.addAll(nums);
            llist.add(list);
        } else{
            HashSet<Integer> copy = new HashSet<>(nums);
            for(int n: nums){
                copy.remove(n);
                path.add(n);
                backtrack(copy, path);
                copy.add(n);
                path.remove(path.size()-1);
            }
        }
    }
}
