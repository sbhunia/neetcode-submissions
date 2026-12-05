class Solution {

    String s;
  
    public List<String> wordBreak(String s, List<String> wordDict) {
        this.s = s;
        //this.wordDict = wordDict;

        //boolean [] dp = new boolean[s.length()+1];

        List<String> [] dp = new List[s.length()+1];

        dp[s.length()] = new ArrayList<String>();
        dp[s.length()].add("");
        for(int si = s.length()-1; si>=0; si-- ){
            dp[si] = new ArrayList<String>();
            for(String word: wordDict){
                if(matchWord(si, word)){
                    // that mean there is a matching word
                    List<String> postSentences = dp[si+word.length()];
                    if(!postSentences.isEmpty()){
                        for(String sentence: postSentences)
                            dp[si].add((word+" "+sentence).strip());
                    }
                } 
            }
        }
        return dp[0];
    }

    boolean matchWord(int si, String word){
        //String word = wordDict.get(li);
        if(s.length()-si < word.length()) 
            return false;
        return word.equals(s.substring(si, si+word.length()));
    }
}