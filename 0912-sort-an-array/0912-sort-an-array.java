class Solution {
    public int[] sortArray(int[] nums) {
        int[] temp = new int[nums.length];
        mergeSort(nums, temp, 0, nums.length - 1);
        return nums;
    }

    private void mergeSort(int[] nums, int[] temp, int l, int r) {
        if(l >= r) return;
        int mid = l + (r - l) / 2;
        mergeSort(nums, temp, l, mid);
        mergeSort(nums, temp, mid + 1, r);
        merge(nums, temp, l, mid, r);
    }

    private void merge(int[] nums, int[] temp, int l, int m, int r) {
        int i = l;
        int j = m + 1;
        int k = l;
        while(i <= m && j <= r) {
            if(nums[i] <= nums[j]) temp[k++] = nums[i++];
            else temp[k++] = nums[j++];
        }

        while(i <= m) temp[k++] = nums[i++];
        while(j <= r) temp[k++] = nums[j++];

        for(int x = l; x <= r; x++) nums[x] = temp[x];
    }
}