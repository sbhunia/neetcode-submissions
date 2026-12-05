class Solution {
    /**
    First get a character freq map.
    then do a sliding window protocol. 
    check the characters inside the window and reduce the freq. if for all characters in substring the freq map is 0 then we know all the characters are enclosed. 
    */
    public List<Integer> partitionLabels(String s) {
        Map<Character, Integer> map = new HashMap<>();
        for(char c: s.toCharArray())
            map.put(c, 1+map.getOrDefault(c,0));
        
        List<Integer> list = new ArrayList<>();
        Set<Character> set = new HashSet();
        int l=0;
        for(int r=0; r<s.length(); r++){
            char c = s.charAt(r);
            set.add(c);

            int count = map.get(c)-1;
            if(count==0){
                map.remove(c);
                set.remove(c);
            } else
                map.put(c, count);
            
            if(set.size()==0){
                list.add(r-l+1);
                l=r+1;
            }
        }
        return list;
    }
}
