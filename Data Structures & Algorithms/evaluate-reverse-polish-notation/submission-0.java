class Solution {
    int eval(int op1, int op2, String token){
        switch(token){
            case "+":
                return op1+op2;
            case "-":
                return op1-op2;
            case "*":
                return op1*op2;
            case "/":
                return op1 / op2;
        }
        return 0;
    }

    public int evalRPN(String[] tokens) {

        Stack<Integer> stack = new Stack<>();
        
        for(String token: tokens){

            switch(token){
                case "+":
                case "-":
                case "*":
                case "/":
                    int op2 = stack.pop();
                    int op1 = stack.pop();
                    stack.push(eval(op1,op2, token));
                    break;
                default:
                    stack.push( Integer.parseInt(token));
            }
            

        }
        return stack.pop();
    }
}
