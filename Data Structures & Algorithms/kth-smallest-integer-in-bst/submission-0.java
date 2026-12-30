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
    PriorityQueue<Integer> maxHeap;
    public int kthSmallest(TreeNode root, int k) {
        maxHeap = new PriorityQueue<>((a, b) -> b - a);
        dfs(root, k);
        return maxHeap.peek();
    }

    private void dfs(TreeNode curr, int k) {
        if (curr.left != null) dfs(curr.left, k);
        if (curr.right != null) dfs(curr.right, k);
        
        maxHeap.offer(curr.val);
        if (maxHeap.size() > k) {
            maxHeap.poll();
        }
    }
}