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
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> path = new ArrayList<>();
        if(root == null) return path;

        dfs(root, targetSum, new ArrayList<>(), path);
        return path;

    }
    private void dfs(TreeNode root, int remainingSum, List<Integer> currentPath, List<List<Integer>> result) {
        currentPath.add(root.val);
        if(root.left == null && root.right == null){
            if(root.val == remainingSum){
                result.add(new ArrayList<>(currentPath));
            }
        }
        if(root.left != null){
            dfs(root.left, remainingSum - root.val, currentPath, result);
        }
        if(root.right != null){
            dfs(root.right, remainingSum - root.val, currentPath, result);
        }
        currentPath.remove(currentPath.size() - 1);
    }
}