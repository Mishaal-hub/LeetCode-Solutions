class Solution {
    public int calculateScore(String word, String chars, int[] limits) {  
        int total = 0;
        int[] count = new int[26];
        for (int i = 0; i < chars.length(); i++) {
            count[chars.charAt(i) - 'a'] = limits[i];
        }
        for (int i = 0; i < word.length(); i++) {
            int index = word.charAt(i) - 'a';
            if (count[index] > 0) {
                total++;
                count[index]--;
            }
        }
        return total;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna