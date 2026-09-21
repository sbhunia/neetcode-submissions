class Solution {

    /*
    for each value of i in [0, len-1]
        count palindrom string with center i and (i,i+1)
    */


    String s;
    int result=0;
    void countSubstrings(int l, int r){
        while(l>=0 && r<s.length()){
            if(s.charAt(l) != s.charAt(r))
                return; // not palindrome. return;
            result++; 
            l--;
            r++;
        }

    }

    public int countSubstrings(String s) {
        this.s = s;
        for(int i=0; i<s.length(); i++){
            countSubstrings(i,i);
            countSubstrings(i,i+1);
        }
        return result;
    }
}
