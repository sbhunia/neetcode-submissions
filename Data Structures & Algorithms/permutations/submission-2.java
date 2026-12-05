class Solution {
    List<List<Integer>> llist = new ArrayList<>();
    public List<List<Integer>> permute(int[] nums) {
        List<Integer> nList = new ArrayList<>();
        for(int n: nums)
            nList.add(n);
        backtrack(nList, new ArrayList<>());
        return llist;
        
    }
    void backtrack(List<Integer> nums, List<Integer> path){
        if(nums.size()==1){
            List<Integer> list = new ArrayList<>(path);
            list.addAll(nums);
            llist.add(list);
        } else{
            for(int i=0; i< nums.size(); i++){
                int n = nums.remove(i);
                path.add(n);
                backtrack(nums, path);
                nums.add(i, n);
                path.remove(path.size()-1);
            }
        }
    }
}
