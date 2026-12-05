class Solution {
    
    public int[] sortArray(int[] nums) {
        
        if(nums.length<=1)
            return nums;
        
        // divide into two halves and merge recursively
        int mid = nums.length/2;
        int[] left = new int[mid];
        int[] right = new int[nums.length-mid];

        for(int i=0; i<mid; i++)
            left[i] = nums[i];
        for(int i=0; i<right.length; i++)
            right[i] = nums[mid+i];
        
        sortArray(left);
        sortArray(right);

        //merge part, i.e. concur

        int l=0, r=0, i=0;

        while(l<left.length && r<right.length){
            if(left[l] < right[r])
                nums[i++] = left[l++];
            else
                nums[i++] = right[r++];
        }
        while(l<left.length)
            nums[i++] = left[l++];
        while(r<right.length)
            nums[i++] = right[r++];
        return nums;
    }
}