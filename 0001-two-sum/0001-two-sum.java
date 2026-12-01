class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> valueToIndex = new HashMap<>();
        for(int i = 0; i < nums.length; i++){
            int currValue = nums[i];
            int comp = target - currValue;
            if(valueToIndex.containsKey(comp)){
                return new int[]{valueToIndex.get(comp),i};
            }
        
        valueToIndex.put(currValue, i);

        }
       return new int[]{}; 
    }
}