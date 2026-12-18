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
        return recursive(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    private boolean recursive(TreeNode curr, long min, long max) {
        boolean left = true;
        boolean right = true;

        if (curr.val <= min || curr.val >= max) return false;

        if (curr.left != null) {
            left = recursive(curr.left, min, (long) curr.val);
        }

        if (curr.right != null) {
            right = recursive(curr.right, (long) curr.val, max);
        }

        return left && right;
   }
}