class Solution {
    public int countSubarrays(int[] nums) {
        int ans = 0;
        int n = nums.length-1;
        for(int i =1; i<n; i++) if(2*(nums[i-1]+nums[i+1]) == nums[i]) ans++;
        return ans;
    }
}