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
    public static int diameterOfBinaryTree(TreeNode root) {
        // to track height of every single node in the tree
        HashMap<TreeNode, Integer> map = new HashMap<>();
        Stack<TreeNode> st = new Stack<>();
        int diameter = 0;

        if(root != null){
            st.add(root);
        }

        while(!st.isEmpty()){
            // i was poping at first. But in postorder traversal, we will start popping when we reach the bottom.
            TreeNode node = st.peek();

            if(node.left != null && !map.containsKey(node.left)){
                st.push(node.left);
            } else if (node.right != null && !map.containsKey(node.right)){
                st.push(node.right);
            }else{
                st.pop();
                int left = map.getOrDefault(node.left, 0);
                int right = map.getOrDefault(node.right, 0);

                map.put(node, 1 + Math.max(left, right));

                diameter = Math.max(diameter, right + left);
            }
        }

        return diameter;
    }
}
