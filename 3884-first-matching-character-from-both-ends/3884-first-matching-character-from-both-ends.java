class Solution {
    public int firstMatchingIndex(String s) {
        int j = s.length()-1, i = 0;
        while(i<=j){
            if(s.charAt(i++) == s.charAt(j--)) return i-1;
        }
        return -1;
    }
}