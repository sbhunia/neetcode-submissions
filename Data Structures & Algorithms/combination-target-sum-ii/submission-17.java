class Solution {
    int[] candidates;
    //Set<List<Integer>> combinationSet=new HashSet<>();
    List<List<Integer>> combinationSet=new ArrayList<>();

    public List<List<Integer>> combinationSum2(int[] candidates, int target) {  
        this.candidates = candidates;
        Arrays.sort(candidates);
        List<Integer> path = new ArrayList<Integer>();
        backtrack(0, path, target);
        //return combinationSet;
        return new ArrayList<>(combinationSet);
    }
    void backtrack(int index, List<Integer> path, int target){
        if(target == 0){
            combinationSet.add(new ArrayList<>(path));
            return;
        } 
        if(target<0 || index>=candidates.length)
            return; // index out of bound. return
        path.add(candidates[index]);
        backtrack(index+1, path, target - candidates[index]);
        path.remove(path.size()-1);

        while (index + 1 < candidates.length && candidates[index] == candidates[index + 1]) {
            index++;
        }

        backtrack(index+1, path, target);
    }
}
