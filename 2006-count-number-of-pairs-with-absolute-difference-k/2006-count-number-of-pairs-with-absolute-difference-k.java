class Solution {
    public int countKDifference(int[] nums, int k) {
        int[] occ = new int[101];
        for(int num: nums) occ[num]++;
        int ans = 0;
        for(int i=1; i<=100; i++){
            int next = i + k;
            if(next>100) break;
            ans += occ[i] * occ[next];
        }
        return ans;
    }
}