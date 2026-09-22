class Solution {

    /*

    x =2
    y =2

    x y _ x y

    A = 3
    B = 1
    C = 1

    


    */

    
    public int leastInterval(char[] tasks, int n) {
        Map<Character, Integer> freqMap = new HashMap<>();
        Map<Character, Integer> blockTill = new HashMap<>();
        Queue<Character> blocked = new ArrayDeque<>();
        PriorityQueue<Character> maxHeap = new PriorityQueue<>( 
                (a,b)->Integer.compare(freqMap.get(b), freqMap.get(a)));



        for(char task : tasks)
            freqMap.put(task, freqMap.getOrDefault(task,0)+1);

        for(char task: freqMap.keySet())
            maxHeap.add(task);

        int time = 0;
        while((!maxHeap.isEmpty() )||  (!blocked.isEmpty())){
            time++;
            if(!maxHeap.isEmpty()){
                //delete a task. reduce frequency
                char task = maxHeap.poll();
                int freq = freqMap.get(task)-1;
                if(freq>0){
                    blockTill.put(task, time+n);
                    blocked.offer(task);
                }
                freqMap.put(task,freq);
                
            }
            if(!blocked.isEmpty()){
                char task = blocked.peek();
                if(time >= blockTill.get(task)){
                   // time = blockTill.get(task);
                    blocked.poll();
                    maxHeap.add(task);  
                }
            } 
        }
        return time;
    }
}
