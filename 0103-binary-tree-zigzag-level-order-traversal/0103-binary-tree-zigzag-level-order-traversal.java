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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {

        List<List<Integer>> res = new ArrayList<>();
        if(root==null) return res ;

        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);
        
        boolean left2Right = true;
        
        while(!q.isEmpty()){
         int size = q.size();
        List<Integer> al = new ArrayList<>();

        for(int i=0;i<size;i++){
          
          TreeNode node = q.poll();
          al.add(node.val);

          if(node.left !=null) q.offer(node.left);
          if(node.right !=null) q.offer(node.right);
        }
        if(left2Right==false){
            Collections.reverse(al);
        }
        res.add(al);
        left2Right=!left2Right;
        }
        return res;
        
    }
}