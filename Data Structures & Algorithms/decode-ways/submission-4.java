class Solution {

    /*
    maintain a table 
    index possibilities
    0 1
    1 1

    at any given index, it could be represented in 2 ways. part 

    10234512809


    */

    boolean validLetter(int l, int r){
        if(l<0 || r>s.length()-1)
            return false;
        if(s.charAt(l)=='1')
            return true;
        if((s.charAt(l)=='2') && (s.charAt(r)<'7'))
            return true;
        else
            return false;
    }
    String s;
    int[] possibilities;

    public int numDecodings(String s) {
        this.s=s;
        possibilities = new int[s.length()];// memoization
        for(int i=0; i<possibilities.length; i++)
            possibilities[i]=Integer.MIN_VALUE;
        return dfs(0);
    }

    int dfs(int i){
        if(i>=s.length())
            return 1; // only one possibility when i reached end of string

        if(possibilities[i] != Integer.MIN_VALUE)
            return possibilities[i];
        
        if(s.charAt(i)=='0')
            return 0;

        // now check if characters at (i),  and (i,i+1) are valid digits.
        // if char at i is valid ltter then count+=dfs(i+1)
        // chartacters at i and i+1 form a valid letter then count+=dfs(i+2)
        
        int count = dfs(i+1);
        if(validLetter(i,i+1))
            count += dfs(i+2);
        possibilities[i] = count; // store in memoization

        return count;
        
    }
}
