class Solution {
    String[] digitToLetters(String digit){
        switch ( digit){
            case "2":
                return new String[] {"a","b","c"};
            case "3":
                return new String[] {"d","e","f"};
            case "4":
                return new String[] {"g","h","i"};
            case "5":
                return new String[] {"j","k","l"};
            case "6":
                return new String[] {"m","n","o"};
            case "7":
                return new String[] {"p","q","r", "s"};
            case "8":
                return new String[] {"t","u","v"};
            case "9":
                return new String[] {"w","x","y","z"};
            default:
                return new String[]{};
        }
    }
    public List<String> letterCombinations(String digits) {
        List<String> result = new ArrayList<String>();
        if(digits.length()==0)
            return result;
        
        List<String> r = letterCombinations(digits.substring(1));
        if(r.size()==0)
            r.add("");


        String[] chars = digitToLetters(digits.substring(0, 1));
        
        for(String c: chars){
            for(String s: r)
                result.add(c+s);
        }
        return result;
    }
}
