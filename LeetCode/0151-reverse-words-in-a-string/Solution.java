class Solution {
    public String reverseWords(String s) {
        String a[] = s.trim().split("\\s+");
        return reverse(a, a.length - 1);
    }
    public static String reverse(String a[], int n) {
        if (n < 0) {
            return "";
        }
        return a[n] + (n > 0 ? " " : "") + reverse(a, n - 1);
    }
}