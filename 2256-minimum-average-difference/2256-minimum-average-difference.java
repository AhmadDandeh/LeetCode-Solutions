class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long leftSum = 0, rightSum = 0;

        for (int num : nums) rightSum += num;

        int minDifference = Integer.MAX_VALUE;
        int result = 0;
        for (int i = 0; i < n; i++) {
            leftSum += nums[i];
            rightSum -= nums[i];

            long leftAvg = leftSum / (i + 1);
            long rightAvg = (i == n - 1) ? 0 : rightSum / (n - i - 1);

            int difference = (int) Math.abs(leftAvg - rightAvg);

            if (difference < minDifference) {
                minDifference = difference;
                result = i;
            }
        }
        return result;
    }
}