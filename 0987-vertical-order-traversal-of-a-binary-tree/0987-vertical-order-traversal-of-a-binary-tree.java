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
    public List<List<Integer>> verticalTraversal(TreeNode root) {

        List<List<Integer>> ans = new ArrayList<>();
        if(root==null) return ans ;

        List<int[]> al = new ArrayList<>();
        dfs(root,0,0,al);

        Collections.sort(al,(a,b)->{

            if(a[0]!=b[0]){
                return a[0]-b[0];  // col
            }
            if(a[1] !=b[1]){
                return a[1]-b[1];    // row
            }
           return a[2]-b[2];
        });

        int prevCol = Integer.MIN_VALUE;

       for(int[] node : al){
        if(node[0] !=prevCol){
            ans.add(new ArrayList<>());
            prevCol=node[0];
        }
        ans.get(ans.size()-1).add(node[2]);
       }
        return ans ;
    }

    private void dfs(TreeNode root , int col , int row , List<int[]> al){

        if(root==null) return ;

        al.add(new int[]{col,row,root.val});
        dfs(root.left,col-1,row+1,al);
        dfs(root.right,col+1,row+1,al);
    }
}