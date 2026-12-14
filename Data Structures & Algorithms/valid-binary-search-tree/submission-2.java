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
    public static boolean isValidBST(TreeNode root) {
        LinkedList<Integer> inOrderList = new LinkedList<>();

        helper(root, inOrderList);
        int prev = inOrderList.get(0);

        for(int i = 1; i < inOrderList.size(); i++){
            int val = inOrderList.get(i);
            if(val <= prev){
                return false;
            }

            prev = val;
        }

        return true;
    }

    public static void helper(TreeNode node, LinkedList<Integer> list){
        if(node == null){
            return;
        }

        helper(node.left, list);
        list.add(node.val);
        helper(node.right, list);
    }
}
