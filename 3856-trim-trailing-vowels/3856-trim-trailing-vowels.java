class Solution {
    public String trimTrailingVowels(String s) {
        String v = "aeiou";
        int i = s.length() - 1;
        while (i >= 0 && v.contains(String.valueOf(s.charAt(i)))) {
            i--;
        }
        return s.substring(0, i + 1);
    }
}