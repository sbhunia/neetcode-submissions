class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        List<List<Integer>> result = new ArrayList<>();

        Arrays.sort(nums);

        for(int i =0; i< nums.length-3; i++){

            for(int j =i+1; j< nums.length-2; j++){
                

                int l=j+1; 
                int r = nums.length-1; 
                while(l<r){

                    long sum = (long) nums[i]+ (long)  nums[j]+ (long)  nums[l]+ (long)  nums[r];

                    if(sum==target){
                        List<Integer> quad = new ArrayList<>();
                        quad.add(nums[i]);
                        quad.add(nums[j]);
                        quad.add(nums[l]);
                        quad.add(nums[r]);
                        result.add(quad);
                        
                        while(l<r && nums[l]==nums[l+1])
                            l++;
                        while(l<r && nums[r]==nums[r-1])
                            r--;
                        l++;
                        r--;
                    } else if(sum<target){
                        l++;
                    } else{ // sum>0
                        r--;
                    }
                }
                while(j< nums.length-2 && nums[j]==nums[j+1])
                    j++;
            }
            while( i< nums.length-3 && nums[i]==nums[i+1])
                i++;
        }
        return result;
    }
}