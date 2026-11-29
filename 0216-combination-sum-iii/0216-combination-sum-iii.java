class Solution {
    List<List<Integer>> ans;
    List<Integer> path;
    public List<List<Integer>> combinationSum3(int k, int n) {
        ans = new ArrayList<>();
        path = new ArrayList<>(k);
        backtrack(n, k, 10);
        return ans;
    }

    private void backtrack(int remaining, int k, int start) {
        int needed = k - path.size();
        if (needed == 0) {
            if (remaining == 0) ans.add(new ArrayList<>(path));
            return;
        }
        for (int i = Math.min(start - 1, remaining); i >= needed; i--) {
            path.add(i);
            backtrack(remaining - i, k, i);
            path.remove(path.size() - 1);
        }
    }
}