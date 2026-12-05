class Solution {

    // checks if se is a subset of s1
    boolean subset(Map<Character, Integer> s1,  Map<Character, Integer> s2){
        for(Character c: s2.keySet()){
            if(s2.get(c) > s1.getOrDefault(c, 0))
                return false;
            
        }
        return true;
    }

    public String minWindow(String s, String t) {

        Map<Character, Integer> sMap = new HashMap<>();
        Map<Character, Integer> tMap = new HashMap<>();
        // for(char c : s.toCharArray())
        //     sMap.put(c, 1+ sMap.getOrDefault(c, 0));
        for(char c : t.toCharArray())
            tMap.put(c, 1+ tMap.getOrDefault(c, 0));

        int l =0, r=0;
        String minString ="";
        char c = s.charAt(r);
        sMap.put(c, 1+ sMap.getOrDefault(c, 0));

        while(l<=r && r< s.length()){
            if(subset(sMap, tMap)){
                if(minString.length()==0 || r-l+1 < minString.length())
                    minString = s.substring(l, r+1);
                c = s.charAt(l);
                sMap.put(c,  sMap.get(c) -1 );
                l++;
            }
            else{
                r++;
                if(r< s.length()){
                    c = s.charAt(r);
                    sMap.put(c, 1+ sMap.getOrDefault(c, 0));
                }
            }
        }
        return minString;
    }
}
