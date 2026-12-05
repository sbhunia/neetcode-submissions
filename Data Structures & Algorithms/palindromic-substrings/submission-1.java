class Solution {
    int count;
    String s;

    public int countSubstrings(String s) {
        this.s=s;
        for(int i=0; i<s.length(); i++){
            countPalindrom(i,i);
            if(i<s.length()-1)
                countPalindrom(i,i+1);
        }
        return count;        
    }
    void countPalindrom(int l, int r){
        while(l>=0 && r<s.length()){
            if(s.charAt(l)!=s.charAt(r))
                return;
            count++;
            l--;
            r++;
        }
    }
}
