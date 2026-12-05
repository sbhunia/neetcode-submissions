class Solution {
    public int compress(char[] chars) {

        int l=0;
        char prev = chars[0];
        int count=1;

        for(int i=1; i<chars.length; i++){
            char c = chars[i];
            if(c==prev){
                count++;
            } else{
                chars[l++] = prev; // the symbol at l
                if(count!=1){
                    for(char cs: Integer.toString(count).toCharArray())
                        chars[l++] = cs; 
                }
                prev = c;
                count=1;
            }
        }
        chars[l++] = prev; // the symbol at l
        if(count!=1){
            for(char cs: Integer.toString(count).toCharArray())
                chars[l++] = cs; 
        }


        return l;
    }
}