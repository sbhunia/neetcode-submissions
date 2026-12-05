class Solution {
    /*
    Consider ( as +1, ) -1, * could be +-1
    go from left to right and keep a counter max and min.
    in the end, if min<=0<=max then we are good
    */
    /*
    This solution follows the hints
    */
    public boolean checkValidString(String s) {
        Stack<Integer> pStack = new Stack<>();
        Stack<Integer> sStack = new Stack<>();

        for(int i = 0; i<s.length(); i++){

            switch(s.charAt(i)){
                case '(':
                    pStack.push(i);
                    break;
                case '*':
                    sStack.push(i);
                    break;
                case ')':
                    if(!pStack.isEmpty())
                        pStack.pop();
                    else if (!sStack.isEmpty())
                        sStack.pop();
                    else // we found closing for which there is no openinnig
                        return false;
                    break;
            }
            
        }
        while(!pStack.isEmpty()){
            int openIndex = pStack.pop();
            if(sStack.isEmpty()) // mismatched
                return false;
            int closeIndex = sStack.pop();
            if(openIndex>closeIndex)
                return false;
        }
        return true;
    
    }
}
