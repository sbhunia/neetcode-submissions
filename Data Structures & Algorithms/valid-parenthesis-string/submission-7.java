class Solution {
    /*
    Consider ( as +1, ) -1, * could be +-1
    go from left to right and keep a counter max and min.
    in the end, if min<=0<=max then we are good
    */
    public boolean checkValidString(String s) {
        int min=0,max=0;

        for(int i=0; i<s.length(); i++){
            switch (s.charAt(i)){
                case '(':
                    min++;
                    max++;
                    break;
                case ')':
                    min--;
                    max--;
                    break;
                case '*':
                    min--;
                    max++;
                    break;
            }
            if(max<0 ) // '(' must come before ')''
                return false;
            min = Math.max(0, min);
        }
        return (min<=0) && (0<=max);
    }
}
