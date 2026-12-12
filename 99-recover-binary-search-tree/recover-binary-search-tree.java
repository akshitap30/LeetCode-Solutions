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
    
         private void collectValues(TreeNode root, ArrayList<Integer> values) {
        if (root == null) return;
        
        collectValues(root.left, values);
        values.add(root.val);
        collectValues(root.right, values);
    }
 
    private void replaceValues(TreeNode root, ArrayList<Integer> values, int[] index) {
        if (root == null) return;
        
        replaceValues(root.left, values, index);
       
        root.val = values.get(index[0]);
        index[0]++;
        replaceValues(root.right, values, index);
    }
 
 
    public void recoverTree(TreeNode root) {
        ArrayList<Integer> values = new ArrayList<>();
        
        collectValues(root, values);
      
        Collections.sort(values);
    
        int[] index = new int[]{0};
        replaceValues(root, values, index);
    }
    }
