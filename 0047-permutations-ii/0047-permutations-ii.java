class Solution {
    List<List<Integer>> ans;
    List<Integer> path;
    boolean[] visited;
    int size;
    public List<List<Integer>> permuteUnique(int[] nums) {
        ans = new ArrayList<>();
        path = new ArrayList<>();
        size = nums.length;
        visited = new boolean[size];
        backtrack(nums);
        return ans;
    }

    private void backtrack(int[] nums){
        if(path.size() == size){
            ans.add(new ArrayList<>(path));
            return;
        }
        Set<Integer> set = new HashSet<>();
        for(int i =0; i<size; i++){
            if (visited[i] || !set.add(nums[i])) continue;
            visited[i] = true;
            path.add(nums[i]);
            backtrack(nums);
            visited[i] = false;
            path.remove(path.size()-1);   
        }
    }
}