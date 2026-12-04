class Solution {
    public int maxVowels(String s, int k) {
        String v = "aeiou";
        int count = 0;
        int max = 0;
        for (int i = 0; i < k; i++) {
            if (v.contains(String.valueOf(s.charAt(i)))) {
                count++;
            }
        }
        max = count;
        for (int i = k; i < s.length(); i++) {
            if (v.contains(String.valueOf(s.charAt(i - k)))) {
                count--;
            }
            if (v.contains(String.valueOf(s.charAt(i)))) {
                count++;
            }
            max = Math.max(max, count);
        }
        return max;
    }
}