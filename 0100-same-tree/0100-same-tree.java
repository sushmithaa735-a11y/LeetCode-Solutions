class Solution {
    public boolean isSameTree(TreeNode p, TreeNode q) {
        // Both empty: same
        if (p == null && q == null) return true;

        // Only one empty, or values differ: not the same
        if (p == null || q == null || p.val != q.val) return false;

        // Compare left and right subtrees
        return isSameTree(p.left, q.left) && isSameTree(p.right, q.right);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna