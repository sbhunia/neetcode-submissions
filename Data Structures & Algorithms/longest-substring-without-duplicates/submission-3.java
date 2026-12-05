class Solution {
    /*
    sliding window start from l=0, r=0;
    keep a hashset for characters in the window.
    increase r till r end of string. 
    If any character is present in the window, the set will have it. in that case increment l till the first occurance of that character is found and eliminate the charters from set.  
    */
    public int lengthOfLongestSubstring(String s) {

        int maxLen = 0;
        
        int l=0;
        HashSet<Character> set = new HashSet<>();

        for(int r =0; r< s.length(); r++){
            if(set.contains(s.charAt(r))){
                while(s.charAt(l) != s.charAt(r)){
                    set.remove(s.charAt(l));
                    l++;
                }
                l++;
            } else{
                set.add(s.charAt(r));
                maxLen = Math.max(maxLen, r-l+1);
            }
        }
        return maxLen;
    }
}
