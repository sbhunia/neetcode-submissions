class Solution {
    /*
    Dynamic programming 

    HashMap for characters for both texts. 

    go with 2 pointers. 

    for(char c1 in: text1){

    */
    String text1;
    String text2;
    static final int NOT_VISITED = -1;

    int [][] common_sub;
    public int longestCommonSubsequence(String text1, String text2) {
        this.text1=text1;
        this.text2=text2;
        common_sub = new int[text1.length()][text2.length()];
        for(int i=0; i< text1.length(); i++)
            for(int j=0; j<text2.length(); j++)
                common_sub[i][j]=NOT_VISITED;
        return dp(0,0);
    }
    int dp(int i1, int i2){
        if(i1==text1.length())
            return 0;
        if(i2==text2.length())
            return 0;
        if(common_sub[i1][i2] != NOT_VISITED)
            return common_sub[i1][i2];
        if(text1.charAt(i1) == text2.charAt(i2))
            common_sub[i1][i2] = 1+ dp(i1+1, i2+1);
        else
            common_sub[i1][i2] = 
                Math.max(dp(i1+1, i2), dp(i1,i2+1));
        return common_sub[i1][i2];
    }

}
