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
    int sum = 0;
    public int rangeSumBST(TreeNode root, int low, int high) {
        List<Integer> ans = new ArrayList<>();
        range(root, low, high, ans);
        return sum;
    }
    public void range(TreeNode root, int low, int high, List<Integer> ans){
        if(root == null) return;
        if(root.val > low){
            range(root.left, low, high, ans);
        }
        if(root.val >= low && root.val<= high){
            sum += root.val;
        }
        if(root.val < high){
            range(root.right, low, high, ans);
        }
    }
}