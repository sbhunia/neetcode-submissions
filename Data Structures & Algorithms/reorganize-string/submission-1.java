class Solution {

    /*
    a=3, b=1,c=1
    abaca
    */
    public String reorganizeString(String s) {

        Map<Character, Integer> freq = new HashMap<>();
        // declare a priority queue descending order with their frequency
        PriorityQueue<Character> pq = new PriorityQueue<>(
            (a,b)->Integer.compare(freq.get(b), freq.get(a))
        );

        for(char c: s.toCharArray())
            freq.put(c, 1+freq.getOrDefault(c,0));
        
        for(char c: freq.keySet())
            pq.add(c);
        
        Character prev=null;
        String result="";
        while(!pq.isEmpty()){
            Character cur = pq.poll();
            // check if prev and current becomes same then delete it
            if(cur.equals(prev))
                return "";
            result+=cur;
            
            freq.put(cur, freq.get(cur)-1);
            // if freq of of prev >0 then add it to pq
            if(prev!=null && freq.get(prev)>0)
                pq.add(prev);
            prev=cur;
        }
        if(result.length()!=s.length())
            return "";
        return result;  
    }
}