class Solution {
    /*
    ()
    ()(), (())
    (()()),((())), ()()(), ()(()),  (())()

    ((()())),(((()))), (()()()), (()(())),  ((())()), ()(()()),()((())), 
    ()()()(), ()()(()),  ()(())()

    */


    Set<String> set = new HashSet<>();
    public List<String> generateParenthesis(int n) {
        backtrack(2*n,  "", 0, 0);
        return new ArrayList<String>(set);
    }
    void backtrack(int remaining, String path, int open, int close){
        if(open<close)
            return;
        if(remaining ==0){
            if(open==close)
                set.add(path);
        } else{
            backtrack(remaining-1, path+"(", open+1, close);
            backtrack(remaining-1, path+")", open, close+1);
        }
    }
}
