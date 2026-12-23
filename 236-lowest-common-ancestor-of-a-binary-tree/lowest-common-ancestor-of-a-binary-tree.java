/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
    TreeNode ans = null;
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        lca(root,  p, q);
        return ans;
    }
    private int lca(TreeNode root, TreeNode p, TreeNode q) {
        if(root == null) {
            return 0;
        }
        int count = 0;
        if(root == p) {
            count++;
        }
        if(root == q) {
            count++;
        }
        count += lca(root.left, p, q);
        count += lca(root.right, p, q);

        if(count == 2) {
            if(ans == null) {
                ans = root;
            }
        }
        return count;
    }
}