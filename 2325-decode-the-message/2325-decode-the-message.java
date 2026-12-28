class Solution {
    public String decodeMessage(String key, String message) {
        char[] map = new char[26];
        char c = 'a';
        for (int i = 0; i < key.length() && c <= 'z'; i++) {
            char k = key.charAt(i);
            if (k != ' ' && map[k - 'a'] == 0) map[k - 'a'] = c++;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < message.length(); i++) {
            char m = message.charAt(i);
            sb.append(m == ' ' ? ' ' : map[m - 'a']);
        }
        return sb.toString();
    }
}