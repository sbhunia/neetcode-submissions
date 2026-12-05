class Solution {
    public int[] plusOne(int[] digits) {
        int c=1;
        int[] result = new int [digits.length];
        for(int i=digits.length-1; i>=0; i--){
            result[i] = (digits[i]+c)%10;
            c = (digits[i]+c)/10;
        }
        if(c>0){
            int [] result2 = new int[digits.length+1];
            result2[0]=c;
            for(int i=0; i<digits.length; i++)
                result2[i+1] =result[i];
            return result2;
        }
        return result;
    }
}
