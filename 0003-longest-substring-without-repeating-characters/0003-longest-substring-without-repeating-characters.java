
class Solution {
    public int lengthOfLongestSubstring(String s) {
        int left = 0;
        int right = 0;
        int maxvalue = 0;
        while(right < s.length()) {
            for(int i = left; i < right; i++) {
                if(s.charAt(i) == s.charAt(right)) {
                    left = i + 1;
                    break;
                }
            }
            maxvalue = Math.max(maxvalue, right-left+1);
            right++;
        }
        return maxvalue;
    }
}
