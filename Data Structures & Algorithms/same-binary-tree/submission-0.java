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
    public boolean isSameTree(TreeNode p, TreeNode q) {
        if(p == null && q == null){
            return true;
        }
        else if((p == null && q != null) || (p != null && q == null)){
            return false;
        }
        Stack<TreeNode> st = new Stack<>();
        Stack<TreeNode> st2 = new Stack<>();
        st.add(p);
        st2.add(q);
        while(!st.isEmpty()){
            TreeNode current1 = st.pop();
            TreeNode current2 = st2.pop();

            if(current1.val != current2.val){
                return false;
            }
            TreeNode leftChild = current1.left;
            TreeNode rleftChild = current2.left;
            TreeNode rightChild = current1.right;
            TreeNode rrightChild = current2.right;



            if(leftChild != null && rleftChild != null){
                st.add(leftChild);
                st2.add(rleftChild);
            } else if( leftChild == null && rleftChild != null){
                return false;
            } else if (leftChild != null && rleftChild == null){
                return false;
            }
            
            if(rightChild != null && rrightChild != null){
                st.add(rightChild);
                st2.add(rrightChild);
            } else if( rightChild == null && rrightChild != null){
                return false;
            } else if (rightChild != null && rrightChild == null){
                return false;
            }
        }



        return true;
    }
}
