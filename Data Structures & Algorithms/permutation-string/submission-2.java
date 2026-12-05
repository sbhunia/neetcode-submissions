class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if(s1.length()>s2.length())
            return false;
        Map<Character, Integer> m1 = new HashMap<>();
        for(char c: s1.toCharArray())
            m1.put(c, 1+m1.getOrDefault(c,0));

        Map<Character, Integer> m2 = new HashMap<>();
        
        for(int i=0; i<s1.length(); i++){
            char c = s2.charAt(i);
            m2.put(c, 1+m2.getOrDefault(c,0));
        }

        for(int l=0, r = s1.length(); r<s2.length(); l++, r++){
            if(m1.equals(m2))
                return true;

            // move window one position 

            // remove the left char from map
            char c = s2.charAt(l);
            int count = m2.get(c) - 1;
            if(count==0)
                m2.remove(c);
            else 
                m2.put(c, count);

            
            //addring the right +1 char to map
            char cr = s2.charAt(r);
            m2.put(cr, 1+m2.getOrDefault(cr,0));    
        }
        return m1.equals(m2);
    }
}
