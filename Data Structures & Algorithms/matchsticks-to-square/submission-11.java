class Solution {
    /*
         ----
        |    |
         ----
         |||||
         |||||

    */


    int[] matchsticks;
    int[] buckets = new int[4];

    public boolean makesquare(int[] matchsticks) {
        this.matchsticks= matchsticks;
        int sum=0;
        for(int m: matchsticks)
            sum+=m;
        if(sum%4!=0)
            return false;
        int length = sum/4;
        
        return backtrack(0, length);
    }

    boolean validBuckets(int length){
        for(int b: buckets)
            if(b>length)
                return false;
        return true;
    }


    boolean backtrack(int i, int length){
        if(!validBuckets(length))
            return false;
        if(i==matchsticks.length)
            return true;
        if(matchsticks[i]>length)
            return false;
        
        for(int j=0; j<buckets.length; j++){
            buckets[j]+= matchsticks[i];
            if(backtrack(i+1, length)) // if valid downstream
                return true;
            else
                buckets[j]-= matchsticks[i];
        }
        return false;
    }

}