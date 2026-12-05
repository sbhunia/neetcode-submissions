class Solution {
    public List<Integer> majorityElement(int[] nums) {
        Map<Integer, Integer> freq = new HashMap<>();
        for(int n: nums){
            freq.put(n, 1+freq.getOrDefault(n,0));

            if(freq.size()>2){
                Set<Integer> freqSet = new HashSet<>(freq.keySet());
                for(int k: freqSet){
                    int newFreq = freq.get(k)-1;
                    if(newFreq==0)
                        freq.remove(k);
                    else
                        freq.put(k,newFreq);
                }
            }

        }
        List<Integer> result = new ArrayList<>();
        for(int k: freq.keySet())
            if(moreOneThird(k, nums))
                result.add(k);
        return result;
        
    }
    boolean moreOneThird(int k, int[] nums){
        int count=0;
        for(int n: nums)
            if(n==k)
                count++;
        return count>nums.length/3;
    }
}