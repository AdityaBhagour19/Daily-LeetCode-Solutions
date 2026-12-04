class Solution {
    public int firstMatchingIndex(String s) {
        for(int i=0;i<s.length();i++) {
            char c = s.charAt(i);
            if(s.charAt(s.length() - i - 1) == c) {
                return i;
            }
        }
        return -1;
    }
}
