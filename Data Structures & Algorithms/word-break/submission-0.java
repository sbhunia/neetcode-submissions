class Solution {

    String s;
    List<String> wordDict;

    boolean matchWord(int si, String word){
        //String word = wordDict.get(li);
        if(s.length()-si < word.length()) 
            return false;
        return word.equals(s.substring(si, si+word.length()));
    }


    public boolean wordBreak(String s, List<String> wordDict) {
        this.s = s;
        this.wordDict = wordDict;

        boolean [] dp = new boolean[s.length()+1];
        dp[s.length()] = true;
        for(int si = s.length()-1; si>=0; si-- ){
            dp[si] = false;
            for(String word: wordDict){
                if(matchWord(si, word)){
                    if(dp[si+word.length()]){
                        dp[si] = true;
                        break;
                    }
                } 
            }
        }
        return dp[0];
    }
}
