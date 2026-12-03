class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        if(nums.length ==0)
        return 0;
        int max = 0;
        for(int i : nums){
            set.add(i);
        }
        for(int i : set){
            if(set.contains(i-1)){
                continue;
            }
            int val = i;
            int count = 1;
            while(set.contains(val+1)){
                count++;
                val++;
            }
            max= Math.max(count,max);
        }
return max;

    }
}