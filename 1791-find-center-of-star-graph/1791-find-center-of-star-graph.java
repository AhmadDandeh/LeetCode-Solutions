class Solution {
    public int findCenter(int[][] edges) {
        HashSet<Integer> set = new HashSet<>(3);
        set.add(edges[0][0]);
        set.add(edges[0][1]);
        return set.contains(edges[1][0])?edges[1][0] : edges[1][1]; 
    }
}