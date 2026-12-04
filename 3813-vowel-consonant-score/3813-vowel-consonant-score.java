class Solution {
    public int vowelConsonantScore(String s) {
        int v = 0, c = 0;
        String vowels = "aeiou";

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (ch >= 'a' && ch <= 'z') {
                if (vowels.indexOf(ch) != -1) {
                    v++;
                } else {
                    c++;
                }
            }
        }

        if (c == 0) return 0;

        return v / c;
    }
}