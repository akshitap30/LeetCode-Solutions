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
class Tuple {
    TreeNode node;
    int row;
    int col;

    Tuple(TreeNode _node, int _row, int _col) {
        node = _node;
        row = _row;
        col = _col;
    }
}

class Solution {
    public List<List<Integer>> verticalTraversal(TreeNode root) {

        // column -> row -> min heap of node values
        TreeMap<Integer, TreeMap<Integer, PriorityQueue<Integer>>> map
            = new TreeMap<>();

        Queue<Tuple> q = new LinkedList<>();

        q.add(new Tuple(root, 0, 0));

        while (!q.isEmpty()) {

            Tuple tuple = q.poll();

            TreeNode node = tuple.node;
            int row = tuple.row;
            int col = tuple.col;

            // Create column if it doesn't exist
            if (!map.containsKey(col)) {
                map.put(col, new TreeMap<>());
            }

            // Create row if it doesn't exist
            if (!map.get(col).containsKey(row)) {
                map.get(col).put(row, new PriorityQueue<>());
            }

            // Add node value
            map.get(col).get(row).add(node.val);

            // Left child
            if (node.left != null) {
                q.add(new Tuple(node.left, row + 1, col - 1));
            }

            // Right child
            if (node.right != null) {
                q.add(new Tuple(node.right, row + 1, col + 1));
            }
        }

        List<List<Integer>> result = new ArrayList<>();

        // Columns are automatically sorted by TreeMap
        for (TreeMap<Integer, PriorityQueue<Integer>> rows : map.values()) {

            List<Integer> column = new ArrayList<>();

            // Rows are automatically sorted by TreeMap
            for (PriorityQueue<Integer> nodes : rows.values()) {

                // Values at the same row and column are sorted
                while (!nodes.isEmpty()) {
                    column.add(nodes.poll());
                }
            }

            result.add(column);
        }

        return result;
    }
}