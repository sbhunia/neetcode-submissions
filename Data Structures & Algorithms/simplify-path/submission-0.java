class Solution {
    public String simplifyPath(String path) {
        Stack<String> stack = new Stack<>();
        path = path+"/";
        String s="";
        for(char c : path.toCharArray()){
            switch(c){
                case '/':
                    switch (s){
                        case ".":
                        case "":
                            break;
                        case "..":
                            if(!stack.isEmpty())
                                stack.pop();
                            break;
                        default:
                            stack.push(s);
                    }
                    s="";
                    break;
                default:
                    s+=c;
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