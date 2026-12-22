
class Solution {
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {

        List<List<Integer>> result = new ArrayList<>();
        List<Integer> path = new ArrayList<>();

        dfs(root, targetSum, path, result);

        return result;
    }

    public void dfs(TreeNode root, int sum,
                    List<Integer> path,
                    List<List<Integer>> result) {

        if (root == null) {
            return;
        }

        // Add current node
        path.add(root.val);

        // Check leaf node
        if (root.left == null && root.right == null) {

            if (sum == root.val) {
                result.add(new ArrayList<>(path));
            }
        }
        else {
            dfs(root.left, sum - root.val, path, result);
            dfs(root.right, sum - root.val, path, result);
        }

        // Backtracking
        path.remove(path.size() - 1);
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna