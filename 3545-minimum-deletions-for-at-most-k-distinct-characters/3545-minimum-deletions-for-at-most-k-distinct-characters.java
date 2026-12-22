class Solution {
    public int minDeletion(String s, int k) {
        int[] count = new int[26];
        int active = 0;
        for(int i=0; i<s.length(); i++){
            int index = s.charAt(i) - 'a';
            if(count[index]++ == 0) active++;
        }
        Arrays.sort(count);
        int ans = 0;
        for(int i=0; i<26 && active>k; i++){
            if(count[i]>0){
                ans += count[i];
                active--;
            }
        }
        return ans;
    }
}