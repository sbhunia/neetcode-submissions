class Solution {
    public int removeDuplicates(int[] nums) {
        if(nums.length<2)
            return nums.length;
        int l=1;
        for(int r=2; r<nums.length; r++){
            if(nums[l]!=nums[r] || nums[l-1]!=nums[r])
                nums[++l] = nums[r];
        }
        
        return l+1;
    }
}