class Solution {
    /*
    [1,2,4,2,3,5,3,4]

    sort the array

    [1,2,2,3,3,4,4,5]

    [1,2,3,4]
    [2,3,4,5]




    */
    public boolean isNStraightHand(int[] hand, int groupSize) {
        if(hand.length % groupSize !=0)
            return false;
        
        Map<Integer, Integer> countMap = new HashMap();
        // First get count of each card 
        for(int card: hand){
            int count =1;
            if(countMap.containsKey(card))
                count+=countMap.get(card);
            countMap.put(card, count);
        }

        // Now, get the min number and deduct them for a set
        while(!countMap.isEmpty()){
            int minCard = Collections.min(countMap.keySet());
            for(int i=0; i< groupSize; i++){
                int card = minCard+i;
                if(!countMap.containsKey(card)){
                    //this card doesn't exist. So, the consicutive card 
                    // is not there.
                    return false;
                }
                else if(countMap.get(card) ==1)
                    countMap.remove(card);
                else
                    countMap.put(card, countMap.get(card)-1);
            }
        }
        return true;
    }
}
