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
    HashMap<Integer, Integer> time = new HashMap<>();
    int start;
    int ans;
    public int amountOfTime(TreeNode root, int start) {
        this.start = start;
        dfs1(root);
        ans = time.get(root.val);
        dfs2(root, ans);
        return ans;
    }
    public int dfs1(TreeNode root) {
        if(root == null) {
            return Integer.MAX_VALUE;
        }
        if(root.val == start) {
            time.put(start, 0);
            return 0;
        }

        int left = dfs1(root.left);
        int right = dfs1(root.right);
        int min = Math.min(left, right);

        if(min != Integer.MAX_VALUE) {
            time.put(root.val, min+1);
            return min+1;
        }

        return min;
    }
    public void dfs2(TreeNode root, int t) {
        ans = Math.max(ans, t);
        if(root.left != null) {
            int newT = time.getOrDefault(root.left.val, t+1);
            dfs2(root.left, newT);
        }
        if(root.right != null) {
            int newT = time.getOrDefault(root.right.val, t+1);
            dfs2(root.right, newT);
        }
    }
}