class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;
        HashMap<Integer, Integer> map = new HashMap<>(n);
        for(int i=0; i<n; i++) map.put(nums[i], i);
        for(int[] o :operations){
            int index = map.remove(o[0]);
            map.put(o[1], index);
            nums[index] = o[1];
        }
        return nums;
    }
}