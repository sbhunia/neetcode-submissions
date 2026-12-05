class Solution {
    /*
    [[4,1,2],[3,2,4]]

    pos 0   1   2   3   4
            4   0
                3   3   0
    */

    public boolean carPooling(int[][] trips, int capacity) {

        PriorityQueue<int[]> minPickup = new PriorityQueue<>(
            (a,b)->Integer.compare(a[1],b[1])
        );
        
        PriorityQueue<int[]> minDrop = new PriorityQueue<>(
            (a,b)->Integer.compare(a[2],b[2])
        );

        for(int[] t: trips){
            minPickup.add(t);
            minDrop.add(t);
        }
        int passenger = 0;
        while(!minPickup.isEmpty()){
            int[] nextPick = minPickup.peek();
            int[] nextDrop = minDrop.peek();
            if(nextDrop[2]<=nextPick[1]){ // drop the passenger
                minDrop.poll();
                passenger -= nextDrop[0]; // reduce passenger
            } else{
                minPickup.poll(); // pickup next passenger
                passenger+= nextPick[0]; // add the passenger
            }
            if(passenger>capacity)
                return false;
        }
        return true;
    }
}