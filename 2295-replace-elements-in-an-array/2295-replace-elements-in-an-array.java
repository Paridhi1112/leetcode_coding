class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {

       HashMap<Integer,Integer>map = new HashMap<>();

       for(int i=0; i<nums.length; i++){

        map.put(nums[i],i);

       } 

       for(var num :operations)
       {
        nums[map.get(num[0])]=num[1];
        map.put(num[1],map.get(num[0]));
       }

       return nums;
    }
}