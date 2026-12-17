class Solution {
    /*
    num1 = "78", num2 = "221"




    */

    String add(String num1, String num2){
        if(num1.length() < num2.length()){
            String t = num1;
            num1=num2;
            num2=t;
        }
        // now, num1 has larger length

        while(num2.length() < num1.length())
            num2 = "0"+num2;

        int c=0;
        String result ="";
        for(int i= num1.length()-1; i>=0; i--){
            int d1 = num1.charAt(i) - '0'; 
            int d2 = num2.charAt(i) - '0';
            int s = d1+d2+c;
            c = s/10;
            s = s%10;
            result = ""+s+result;
        }
        if(c>0)
            result = ""+c+result;
        return result;
    }

    public String multiply(String num1, String num2) {
        
        String res =  "0";
        String trailing = "";

        for(int j=num2.length()-1; j>=0; j--){
            int d2 = num2.charAt(j) - '0';
            if(d2!=0){
                // multiply num1 with digit
                int c = 0;
                String oneDigitMul = trailing;
                for(int i= num1.length()-1; i>=0; i--){
                    int d1 = num1.charAt(i) - '0';
                    int sum = d1*d2 + c;
                    c = sum/10;
                    sum = sum%10;
                    oneDigitMul = ""+sum+oneDigitMul;
                }
                if(c>0)
                    oneDigitMul = "" + c + oneDigitMul;
                res = add(res, oneDigitMul);
            }

            // now move the trailing one position left
            trailing = trailing+"0";
        }
        return res;

    }
}
