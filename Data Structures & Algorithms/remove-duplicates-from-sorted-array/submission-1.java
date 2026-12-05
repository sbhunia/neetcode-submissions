class Solution {
    public int removeDuplicates(int[] nums) {
        //int prev = nums[0];
        int l=0; 
        for(int r=1; r<nums.length; r++){
            if(nums[l] != nums[r])
                nums[++l]= nums[r];
        }
        return l+1;
    }
}