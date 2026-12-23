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
    int ans = 0;
    public int pathSum(TreeNode root, int targetSum) {
        sum(root, targetSum);
        return ans;
    }
    public void sum(TreeNode root, int targetSum) {
        if(root == null) {
            return;
        }
        path(root, 0, targetSum);
        sum(root.left, targetSum);
        sum(root.right, targetSum);
    }
    public void path(TreeNode root, long curr, int target) {
        if(root == null) {
            return;
        }
        long newCurr = curr+root.val;
        path(root.left, newCurr, target);
        path(root.right, newCurr, target);
        if(newCurr == target) {
            ans++;
        }
    }
}