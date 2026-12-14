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
    public int goodNodes(TreeNode root) {
        HashMap<TreeNode, Integer> map = new HashMap<>();
        Queue<TreeNode> qu = new LinkedList<>();
        int counter = 0;

        if(root != null){
            qu.add(root);
        } else{
            return 0;
        }

        while(!qu.isEmpty()){
            TreeNode node = qu.poll();
            int a;
            if(!map.containsKey(node)){
                a = node.val;
            }
            else{
                a = map.get(node);
            }

            if(node.left != null && node.left.val >= a){
                counter++;
                qu.add(node.left);
            }
            else if(node.left != null && node.left.val < a){
                map.put(node.left, a);
                qu.add(node.left);
            }
            if(node.right != null && node.right.val >= a){
                counter++;
                qu.add(node.right);
            }
            else if(node.right != null && node.right.val < a){
                map.put(node.right, a);
                qu.add(node.right);
            }
        }

        
        return counter + 1;
    }
}
