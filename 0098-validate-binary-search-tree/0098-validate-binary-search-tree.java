/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Solution {
    public boolean isValidBST(TreeNode root) {
        return validate(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    private boolean validate(TreeNode root, long min, long max) {

        // Base case
        if (root == null) {
            return true;
        }

        // Check current node
        if (root.val <= min || root.val >= max) {
            return false;
        }

        // Check left subtree
        boolean left = validate(root.left, min, root.val);

        // Check right subtree
        boolean right = validate(root.right, root.val, max);

        return left && right;
    }
}
