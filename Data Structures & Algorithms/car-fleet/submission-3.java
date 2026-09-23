class Solution {
    /* Sort the position array. change the speed array accordingly.
        Now, for each i, check when the car is reaching. if it reaching faster than previous one, it will join the fleet. If this car is reaching after the last fleet, it will form a new fleet. 
    */
    public int carFleet(int target, int[] position, int[] speed) {
        int[][] pair = new int[position.length][2];
        for(int i=0; i<position.length; i++){
            pair[i][0] = position[i];
            pair[i][1] = speed[i];
        }
        Arrays.sort(pair, 
            (a,b)->Integer.compare(b[0],a[0])
            );

        //int [] time = new int[position.length];
        float curMax = -1;
        int group=0;
        for(int i=0; i<position.length; i++){
            int pos = pair[i][0]; 
            int spd = pair[i][1];
            float time = ((float)target-pos)/spd;
            if(time>curMax){
                group++;
                curMax=time;
            } 
        }
        return group;

    }


}
