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
    List<List<Integer>> res = new ArrayList<>();

    public List<List<Integer>> levelOrder(TreeNode root) {
        addToList(root, 0);
        return res;
    }

    private void addToList(TreeNode root, int depth) {
        if (root == null) return;
        if (res.size() == depth) res.add(new ArrayList<>());
        res.get(depth).add(root.val);
        addToList(root.left, depth+1);
        addToList(root.right, depth+1);
    }
}
