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
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> values = new ArrayList<>();
        Queue<TreeNode> qu = new LinkedList<>();
        Queue<TreeNode> qu_child = new LinkedList<>();
        if(root != null){
            qu.add(root);
        }
        else{
            return result;
        }

        while(true){
            if(qu.isEmpty()){
                result.add(values);
                values = new ArrayList<>();
                if(qu_child.isEmpty()){
                    break;
                }
                qu = qu_child;
                qu_child = new LinkedList<>();
            }

            TreeNode node = qu.poll();
            values.add(node.val);
            if(node.left != null){
                qu_child.add(node.left);
            }
            if(node.right != null){
                qu_child.add(node.right);
            }

        }
        return result;
    }
}
