class Solution {
    public String decodeString(String s) {
        
        Stack<Character> stack = new Stack<>();
        for(char c: s.toCharArray()){
            if(c >='0' && c<='9'){
                stack.push(c);
            } else if(c>= 'a' && c<= 'z'){
                    stack.push(c);
            } else if( c=='['){
                stack.push(c);
            } else{ // i.e. c==']'
                String chars = "";
                while(!stack.isEmpty()){
                    char x = stack.pop();
                    if(x=='[')
                        break;
                    else
                        chars = x +chars;
                }
                int num = 0;
                for(int i=1; !stack.isEmpty(); i*=10){
                    char x = stack.peek();
                    if(x >='0' && x<='9'){
                        num = num+ (x - '0' )*i;
                        stack.pop();
                    }
                    else
                        break;
                }
                String result = "";
                for(int i=1; i<=num; i++)
                    result += chars;
                for(char x: result.toCharArray())
                    stack.push(x);
                
            }
        }
        String result = "";
        while(!stack.isEmpty())
            result = stack.pop() + result;
        return result;    
    }
}