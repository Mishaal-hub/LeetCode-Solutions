class Solution {
    public String longestPalindrome(String s) {
        int start = 0;
        int max = 0;

        for (int i = 0; i < s.length(); i++) {
            int left = i;
            int right = i;

            while (left >= 0 && right < s.length() &&
                   s.charAt(left) == s.charAt(right)) {
                left--;
                right++;
            }

            if (right - left - 1 > max) {
                max = right - left - 1;
                start = left + 1;
            }

            left = i;
            right = i + 1;

            while (left >= 0 && right < s.length() &&
                   s.charAt(left) == s.charAt(right)) {
                left--;
                right++;
            }

            if (right - left - 1 > max) {
                max = right - left - 1;
                start = left + 1;
            }
        }

        return s.substring(start, start + max);
    }
}