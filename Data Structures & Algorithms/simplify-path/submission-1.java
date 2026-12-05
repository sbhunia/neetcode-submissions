class Solution {
    public String simplifyPath(String path) {
        Stack<String> stack = new Stack<>();
        path = path+"/";
        String token="";
        for(char c : path.toCharArray()){
            switch(c){
                case '/':
                    switch (token){
                        case ".":
                        case "":
                            break;
                        case "..":
                            if(!stack.isEmpty())
                                stack.pop();
                            break;
                        default:
                            stack.push(token);
                    }
                    token="";
                    break;
                default:
                    token+=c;
            }
        }
        String result="";
        while(!stack.isEmpty())
            result = "/"+stack.pop()+result;
        if(result.length()==0)
            result="/";
        return result;
    }
}