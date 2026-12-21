class Solution {
    int i = 0;

    public String decodeString(String s) {
        return solve(s);
    }

    public String solve(String s) {
        StringBuilder res = new StringBuilder();

        while (i < s.length() && s.charAt(i) != ']') {

            char ch = s.charAt(i);

            if (ch >= '0' && ch <= '9') {
                int num = 0;

                while (i < s.length() && Character.isDigit(s.charAt(i))) {
                    num = num * 10 + (s.charAt(i) - '0');
                    i++;
                }

                i++; // Skip '['

                String str = solve(s);

                i++; // Skip ']'

                while (num-- > 0) {
                    res.append(str);
                }
            }
            else {
                res.append(ch);
                i++;
            }
        }

        return res.toString();
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna