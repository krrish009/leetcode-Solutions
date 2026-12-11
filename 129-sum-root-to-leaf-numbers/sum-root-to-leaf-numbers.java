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
    int totalSum = 0;

    public int sumNumbers(TreeNode root) {
        totalSum = 0;
        preorder(root,0);
        return totalSum;
    }
    public void preorder(TreeNode root,int CurrentSum){
        if(root == null) return;
        CurrentSum = CurrentSum * 10 + root.val;
        if(root.left == null && root.right == null){
            totalSum += CurrentSum;
        }
        preorder(root.left,CurrentSum);
        preorder(root.right,CurrentSum);
    }
}