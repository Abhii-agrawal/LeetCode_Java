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
    int maxSum;
    public int maxPathSum(TreeNode root) {

        maxSum=Integer.MIN_VALUE;
        solve(root);

        return maxSum;
        
    }
    private int solve(TreeNode root){

        if(root==null) return 0;

        int l = solve(root.left);
        int r = solve(root.right);
         
        int Niche= l+r+root.val;
        int KoiEkAcha = Math.max(l,r)+root.val;
        int rootAcha= root.val;

        maxSum = Math.max(maxSum,Math.max(Niche,Math.max(KoiEkAcha,rootAcha)));

        return Math.max(KoiEkAcha,rootAcha);
    }
}