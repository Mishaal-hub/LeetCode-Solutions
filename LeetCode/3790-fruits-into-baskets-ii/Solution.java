class Solution {
    public int numOfUnplacedFruits(int[] fruits, int[] baskets) {
        int j = 0;
        boolean used[] = new boolean[baskets.length];
        for (int i = 0; i < fruits.length; i++) {
            boolean placed = false;
            for (int k = 0; k < baskets.length; k++) {
                if (!used[k] && fruits[i] <= baskets[k]) {
                    used[k] = true;
                    placed = true;
                    break;
                }
            }
            if (!placed) {
                j++;
            }
        }
        return j;
    }
}