class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int [] result = new int[temperatures.length];
        Stack<Integer> stack = new Stack<>();

        for(int i=0; i< temperatures.length; i++){
            while( (!stack.isEmpty()) 
                && temperatures[stack.peek()] <  temperatures[i]){
                    int j = stack.pop();
                    result[j] = i-j; // distance from j to current index
            }
            stack.push(i);
        }
        while(!stack.isEmpty()){
            int j = stack.pop();
            result[j]=0;
        }
        return result;
    }
}
