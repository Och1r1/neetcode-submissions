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
    public static int kthSmallest(TreeNode root, int k){
        ArrayList<Integer> ls = new ArrayList<>();
        helper(root, ls);

        return ls.get(k - 1);
    }

    public static void helper(TreeNode node, ArrayList<Integer> ls){
        if(node == null) return;

        helper(node.left, ls);
        ls.add(node.val);
        helper(node.right, ls);
    }
}
