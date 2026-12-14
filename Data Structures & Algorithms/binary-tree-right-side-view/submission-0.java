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
    public List<Integer> rightSideView(TreeNode root){
        List<Integer> result = new ArrayList<>();
        Queue<TreeNode> qu = new LinkedList<>();
        Queue<TreeNode> qu_child = new LinkedList<>();
        if(root != null){
            qu.add(root);
        }
        else{
            return result;
        }

        while(true){
            TreeNode node = qu.poll();

            if(node.left != null){
                qu_child.add(node.left);
            }
            if(node.right != null){
                qu_child.add(node.right);
            }

            if(qu.isEmpty()){
                result.add(node.val);
                if(qu_child.isEmpty()){
                    break;
                }
                qu = qu_child;
                qu_child = new LinkedList<>();
            }
        }

        return result;
    }
}
