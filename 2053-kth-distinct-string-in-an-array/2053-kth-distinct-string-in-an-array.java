class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String, Integer> map = new HashMap<>(arr.length);
        for(String s: arr) map.merge(s, 1, Integer::sum);
        for(String s: arr) if (map.get(s) == 1 && --k == 0) return s;
        return "";
    }
}