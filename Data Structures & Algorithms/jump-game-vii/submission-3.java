class Solution {
    /**
    Take sliding window. l, r,. Initialize them to 0.
    Then check the max range you can go from left to right. increase r to range. and move l to next 0.
    **/
    String s;
    int minJump, maxJump;
    boolean[] dp;
    public boolean canReach(String s, int minJump, int maxJump) {
        // this.s = s;
        // this.minJump=minJump;
        // this.maxJump = maxJump;
        // dp = new int[s.length()];
        // Arrays.fill(dp, -1);
        // if(s.charAt(s.length()-1) == '0'){
        //     dp[s.length()-1] = 1;    
        // }
        // else
        //     return false;
        // return dfs(0) == 1;

        dp = new boolean[s.length()];
        if(s.charAt(s.length()-1) == '0')
             dp[s.length()-1] = true;   
        else
            return false; 
        
        for(int i = s.length()-2; i>=0 ; i--){
            
            if(s.charAt(i)=='1'){
                dp[i] = false;
            }
            else{
                for(int j = i+minJump; j<=Math.min(i+maxJump, s.length()-1); j++)
                    if(dp[j]){
                        dp[i] = true;
                        break;
                    }
            }
        }
        return dp[0];        
    }
    // int dfs(int i){
    //     if(i >= s.length())
    //         return 0;
    //     if(dp[i]!=-1)
    //         return dp[i] ;
        

    //     dp[i] = 0;
    //     if(s.charAt(i) == '0'){
    //         for(int j = minJump; j<=maxJump; j++){
    //             if(dfs(i+j)==1){
    //                 dp[i] = 1;
    //                 break;
    //             }
    //         }
    //     }
    //     return dp[i] ;
    // }
}