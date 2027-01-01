class Solution {
    public int maximumDifference(int[] nums) {
        int ans = -1, n = nums.length;
        int min = nums[0];
        for(int i =1; i<n; i++){
            if (nums[i] > min) ans = Math.max(ans, nums[i] - min);
            else min = nums[i];
        }
        return ans;
    }
}