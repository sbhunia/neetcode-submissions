class Solution {
    /*[[1,3],[1,5],[6,7]]
    go one by one and add them to the list.
    at every iteration check if the current interval start time < prev end time
    if so, make the previous ent time to max(prev.end, current end)
    */

    public int[][] merge(int[][] intervals) {
        //sort the array according to the first value or start time
        Arrays.sort(intervals, Comparator.comparingInt(x -> x[0]));

        List<int[]> list = new ArrayList<>();
        list.add(intervals[0]);
        for(int i = 1; i< intervals.length; i++){
            int[] prev = list.get(list.size()-1);
            if(prev[1] >= intervals[i][0]) //prev end is more than current start
                prev[1] = Math.max(prev[1], intervals[i][1]);
            else
                list.add(intervals[i]);
        }
        return list.toArray(new int[0][2]);
        
    }
}
