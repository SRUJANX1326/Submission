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
    List<Integer> node=new ArrayList();
    public void BFS(TreeNode root){
        Queue<TreeNode> Q=new ArrayDeque();
        Q.add(root);
        while(!Q.isEmpty()){
            int len=Q.size();
            int max=Integer.MIN_VALUE;
            for(int i=0;i<len;i++){
                TreeNode temp=Q.poll();
                if(temp.val>max) max=temp.val;
                if(temp.left!=null) Q.add(temp.left);
                if(temp.right!=null) Q.add(temp.right);
            }
            node.add(max);
        }
    }
    public List<Integer> largestValues(TreeNode root) {
        if(root==null) return node;
        BFS(root);
        return node;
    }
}