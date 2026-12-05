class Solution {
    public int maxProduct(int[] nums) {
        int global_max = nums[0];
        int min =1, max =1;
        for(int n: nums){
            if(n==0){
                min=1;
                max=1;
                global_max = Math.max(global_max, 0);
            } else{ 
                if(n>0){
                    min = Math.min(n, min*n);
                    max = Math.max(n, max*n);
                } else{
                    int tmp = Math.min(n, max*n);
                    max = Math.max(n, min*n);
                    min = tmp;
                }
                global_max = Math.max(global_max, max);
            }
        }
        return global_max;
    }
}
