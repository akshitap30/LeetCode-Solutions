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
    class BSTIterator {
    private Stack<TreeNode> st;
    private boolean reverse; 
    
   
    private void pushAll(TreeNode node) {
        while (node != null) {
            st.push(node);
            
            if (reverse == true) {
                node = node.right;
            } else {
                node = node.left;
            }
        }
    }
 
    public BSTIterator(TreeNode root, boolean isReverse) {
        st = new Stack<>();
        reverse = isReverse;
        pushAll(root);
    }
    
   
    public int next() {
        TreeNode topNode = st.pop();
        
        if (reverse == true) {
            pushAll(topNode.left);
        } 
       
        else {
            pushAll(topNode.right);
        }
        
        return topNode.val;
    }
}
    public boolean findTarget(TreeNode root, int k) {
        if (root == null) return false;
        
        BSTIterator leftIter = new BSTIterator(root, false);
        BSTIterator rightIter = new BSTIterator(root, true);
        
        int i = leftIter.next();
        int j = rightIter.next();

        while (i < j) {
            int currentSum = i + j;
       
            if (currentSum == k) {
                return true;
            }
           
            if (currentSum < k) {
                i = leftIter.next();
            } 
           
            else {
                j = rightIter.next();
            }
        }
        
        return false;
    }
}