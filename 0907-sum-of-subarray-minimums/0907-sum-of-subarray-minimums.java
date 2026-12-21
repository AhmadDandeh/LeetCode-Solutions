class Solution {
    public int sumSubarrayMins(int[] arr) {
        long ans = 0;
        int MOD = 1000000007, n = arr.length;
        Deque<Integer> stack = new ArrayDeque<>();
        for(int i=0; i<n; i++){
            while(!stack.isEmpty() && arr[i] < arr[stack.peekLast()]){
                int index = stack.removeLast();
                int left = stack.isEmpty()? -1:stack.peekLast();
                long count = (long) (index - left) * (i - index);
                ans = (ans + arr[index] * count) % MOD;
            }
            stack.addLast(i);
        }
        while(!stack.isEmpty()){
            int index = stack.removeLast();
            int left = stack.isEmpty()? -1:stack.peekLast();
            long count = (long) (index - left) * (n - index);
            ans = (ans + arr[index] * count) % MOD;
        }
        return (int) ans;
    }
}