class Solution {
    public double averageWaitingTime(int[][] customers) {

        double total_wait = 0;

        int chefFreeTime = 0;

        for(int i=0; i< customers.length; i++){
            int arrival = customers[i][0];
            int time = customers[i][1];

            int cookingStart = Math.max(chefFreeTime, arrival);
            chefFreeTime = cookingStart+time;
            total_wait+= (chefFreeTime-arrival);
        }
        return total_wait/customers.length;
    }
}