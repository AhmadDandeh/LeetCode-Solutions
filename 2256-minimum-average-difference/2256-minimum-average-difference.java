class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long leftSum = 0, rightSum = 0;

        for (int num : nums) rightSum += num;

        long minDifference = Long.MAX_VALUE;
        int result = 0;
        for (int i = 0; i < n; i++) {
            leftSum += nums[i];
            rightSum -= nums[i];

            long leftAvg = leftSum / (i + 1);
            long rightAvg = (i == n - 1) ? 0 : rightSum / (n - i - 1);

            long difference = Math.abs(leftAvg - rightAvg);

            if (difference < minDifference) {
                minDifference = difference;
                result = i;
            }
        }
        return result;
    }
}