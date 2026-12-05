class Solution {
    public int maxFrequency(int[] nums, int k) {
        Arrays.sort(nums);
        // sliding window 
        int l=0, max =nums[l], maxLen=1;
        for(int r=1; r< nums.length; r++){
            if(nums[r] > max){ // then you are not using any operation
                while((nums[r]-max) * (r-l) > k && l<nums.length){
                    k+= max-nums[l];
                    l++;
                    //k-= (nums[r]-max) * (r-l);
                } 
                k-= (nums[r]-max) * (r-l);
                max = nums[r];
            }
            maxLen = Math.max(maxLen, r-l+1);
        }
        return maxLen;  
    }
}