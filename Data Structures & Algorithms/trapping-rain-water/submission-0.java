class Solution {
    public int trap(int[] height) {

        int [] rlMaxima = new int[height.length];

        rlMaxima[height.length-1] = height[height.length-1];
        for(int i = height.length-2; i>=0; i--)
            rlMaxima [i] = Math.max(height[i], rlMaxima [i+1]);

        int leftMax = 0;
        int waterSum=0;

        for(int i=0; i<height.length-1; i++){
            
            int columnWater = Math.min(leftMax, rlMaxima[i+1]) - height[i];

            if(columnWater>0)
                waterSum+=columnWater;
            
            leftMax = Math.max(leftMax, height[i]);
        }
        return waterSum;
        
    }
}
