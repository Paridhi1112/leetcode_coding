class Solution {
    public int minimumAverageDifference(int[] nums) {

        int n = nums.length;
        long rightSum = 0;
        for (int num : nums) {
            rightSum += num;
        }
        long leftSum = 0;
        long minAvgDiff = Integer.MAX_VALUE;
        int minIndex = 0;

        for(int i = 0; i < n; i++){
            leftSum+= nums[i];
            rightSum-= nums[i];

            long leftAvg = leftSum / (i + 1);
           long rightAvg = (i == n - 1) ? 0 : rightSum / (n - i - 1);

           long diff = Math.abs(leftAvg - rightAvg);

            if (diff < minAvgDiff) {
                minAvgDiff = diff;
                minIndex = i;
            }
        }
    return minIndex;

        
    }
}