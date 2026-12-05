class Solution {
    /**
    keep track of previous interval and go through all the sorted intervals.

    if prev.end > current.start then it is overlapping.
        then if(prev.end>current.end). prev = current
    else
        move to next iterval and count++
    */
    public int eraseOverlapIntervals(int[][] intervals) {

        Arrays.sort(intervals, ( (a,b)-> Integer.compare(a[0],b[0])));
        
        int[] prev = intervals[0];
        int count =1;
        for(int i=1; i<intervals.length; i++){
            if(prev[1]>intervals[i][0]) {
                //overlapping interval
                if(prev[1]>intervals[i][1]){ 
                    // prv is ending later. so, discard prev.                
                    prev = intervals[i];
                } //else discard current interval
            } else{ //nonoverlapping interval
                prev = intervals[i];
                count++;
            }
        }
        return intervals.length-count;
    }
}
