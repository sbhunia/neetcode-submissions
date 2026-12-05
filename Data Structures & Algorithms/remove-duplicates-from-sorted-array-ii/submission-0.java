class Solution {
    public int removeDuplicates(int[] nums) {
        int l=0;
        int count=1;

        for(int r=1; r< nums.length; r++){
            if(nums[l]!=nums[r]){
                nums[++l] = nums[r];
                count=1;
            } else if(count<2){
                nums[++l] = nums[r];
                count++;
            }
        }
        return l+1;
        
    }
}