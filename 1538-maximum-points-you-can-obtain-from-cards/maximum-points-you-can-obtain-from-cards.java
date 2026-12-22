class Solution {
    public int maxScore(int[] nums, int k) {
        int lSum = 0;
        int rSum = 0;
        int maxSum = 0;

        for (int i = 0; i < k; i++) {
            lSum += nums[i];
        }
            maxSum = lSum;

        int rindex = nums.length - 1;
        for (int i = k - 1; i >= 0; i--) {
            lSum = lSum - nums[i];
            rSum = rSum +  nums[rindex];
            rindex--;
        maxSum = Math.max(maxSum, lSum + rSum);
        }
        return maxSum;        
    }
}