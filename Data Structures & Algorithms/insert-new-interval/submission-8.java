class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {

        List<int[]> list = new ArrayList<>();

        //first copy the intervals to list for which start time is 
        // less than the newinterval start

        int i = 0;

        while(i<intervals.length && intervals[i][0]<=newInterval[0]){
            list.add(intervals[i]);
            i++;
        }
        // at this point intervals[i] start is higher than newinterval
        
        if(i>0 && intervals[i-1][1] >= newInterval[0]){
            // that means newinterval overlaps with previous interval
            //merge the previous interval with newInterval
            list.get(list.size()-1)[1] = Math.max(intervals[i-1][1], newInterval[1]);
        } else{
            list.add(newInterval); // add the newinterval
        }
        //discard the intervals for which start time less than 
        //end of new intervals
        while(i<intervals.length && intervals[i][0] <= newInterval[1]){
            list.get(list.size()-1)[1] = Math.max(newInterval[1], intervals[i][1]);
            i++;
        }
        while(i<intervals.length){
            list.add(intervals[i]);
            i++;
        }
        return list.toArray(new int[0][]);

    }
}
