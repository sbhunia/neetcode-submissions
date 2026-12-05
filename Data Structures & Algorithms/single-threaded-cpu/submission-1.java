class Solution {
    class Task{
        int index;
        int enq;
        int proc;
        
        Task(int index, int enq, int proc){
            this.index=index;
            this.enq=enq;
            this.proc=proc;

        }
    }
    
    public int[] getOrder(int[][] tasks) {
        PriorityQueue<Task> minStart = new PriorityQueue<>(
            (a,b)->( a.enq-b.enq));
        
        for(int i=0; i<tasks.length; i++){
            minStart.add(new Task(i, tasks[i][0], tasks[i][1]));
        }

        PriorityQueue<Task> shortesProc = new PriorityQueue<>(
            (a,b)->( (b.proc==a.proc) ? a.index-b.index :  a.proc-b.proc));

        int [] result = new int[tasks.length];
        int i=0;
        int clock = 0;
        while(! (minStart.isEmpty() && shortesProc.isEmpty() )){
            
            if(!minStart.isEmpty())
                clock = Math.max (clock, minStart.peek().enq);
            while(!minStart.isEmpty() && clock>= minStart.peek().enq){
                shortesProc.offer(minStart.poll());
            }

            if(!shortesProc.isEmpty()){
                Task t = shortesProc.poll();
                result[i++] = t.index;
                clock+= t.proc; // forward the clock by proc time
            }
        }
        return result;
    }
}