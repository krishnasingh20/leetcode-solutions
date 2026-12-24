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
    HashMap<TreeNode, Integer> dis = new HashMap<>();
    List<Integer> ans = new ArrayList<>();
    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
        if(k == 0) {
            ans.add(target.val);
            return ans;
        }

        dfs1(root, target);
        dfs2(root, dis.get(root), k);

        return ans;
    }
    public int dfs1(TreeNode root, TreeNode target) {
        if(root == null) {
            return Integer.MAX_VALUE;
        }
        if(root == target) {
            dis.put(target, 0);
            return 0;
        }

        int left = dfs1(root.left, target);
        int right = dfs1(root.right, target);
        int min = Math.min(left, right);

        if(min != Integer.MAX_VALUE) {
            dis.put(root, min+1);
            return min+1;
        }

        return min;
    }
    public void dfs2(TreeNode root, int curr, int k) {
        if(dis.get(root) == k) {
            ans.add(root.val);
        }
        if(root.left != null) {
            if(!dis.containsKey(root.left)) {
                dis.put(root.left, curr+1);
            }
            int newCurr = dis.get(root.left);
            dfs2(root.left, newCurr, k);
        }
        if(root.right != null) {
            if(!dis.containsKey(root.right)) {
                dis.put(root.right, curr+1);
            }
            int newCurr = dis.get(root.right);
            dfs2(root.right, newCurr, k);
        }
    }
}