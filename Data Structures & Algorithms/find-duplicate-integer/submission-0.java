class Solution {
    public int findDuplicate(int[] nums) {
        /*
        O(n) time and O(n) space complexity
        */
        int [] freq = new int[nums.length];
        for(int n: nums)
            freq[n]++;
        for(int i=0; i<freq.length; i++)
            if(freq[i] >1)
                return i;
        return -1;
    }
}
