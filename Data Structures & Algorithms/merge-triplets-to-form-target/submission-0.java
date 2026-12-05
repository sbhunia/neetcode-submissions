class Solution {
    public boolean mergeTriplets(int[][] triplets, int[] target) {

        int [] maxTriplet = new int[3]; // default 0
        
        for(int i=0; i<triplets.length; i++){

            boolean isCandidate = true;
            for(int j=0; j<3; j++)
                if(triplets[i][j] > target[j])
                    isCandidate = false;
            
            if(isCandidate){
                for(int j=0; j<3; j++)
                    maxTriplet[j] = Math.max(maxTriplet[j], triplets[i][j]);
            }

        }
        for(int j=0; j<3; j++)
            if(maxTriplet[j] !=target[j])
                return false;
        return true;
    }
}
