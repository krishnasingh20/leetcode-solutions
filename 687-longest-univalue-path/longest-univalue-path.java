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
    public int longestUnivaluePath(TreeNode root) {
        if(root == null) {
            return 0;
        }
        univalue(root);
        return ans-1;
    }
    private int[] univalue(TreeNode root) {
        if(root == null) {
            return new int[]{-10001, 0};
        }
        int curr = 1;
        int[] left = univalue(root.left);
        int[] right = univalue(root.right);

        if(left[0] == root.val && right[0] == root.val) {
            ans = Math.max(ans, 1 + left[1] + right[1]);
            return new int[]{root.val, Math.max(left[1], right[1]) + 1};
        }
        else if(left[0] == root.val) {
            ans = Math.max(ans, left[1] + 1);
            return new int[]{root.val, 1 + left[1]};
        }
        else if(right[0] == root.val) {
            ans = Math.max(ans, right[1] + 1);
            return new int[]{root.val, right[1] + 1};
        }
        else {
            ans = Math.max(ans, 1);
            return new int[]{root.val, 1};
        }
    }
}