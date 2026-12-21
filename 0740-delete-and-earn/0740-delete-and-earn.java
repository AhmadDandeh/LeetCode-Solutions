class Solution {
    public int deleteAndEarn(int[] nums) {
        int[] count = new int[20001];
        int max = 0;
        for(int num:nums){
            count[num]++;
            max = Math.max(max, num);
        }
        int x1 = 0, x2 = count[1], x3 = 0;
        for(int i = 2; i<=max; i++){
            x3 = Math.max(x2, x1+i*count[i]);
            x1 = x2;
            x2 = x3;
        }
        return x2;
    }
}