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
    ArrayList<TreeNode> nodes=new ArrayList();
    public void traverse(TreeNode root){
        if(root==null) return;
        nodes.add(root);
        traverse(root.left);
        traverse(root.right);
    }
    public void flatten(TreeNode root) {
        traverse(root);
        for(int i=0;i<nodes.size()-1;i++){
            nodes.get(i).right=nodes.get(i+1);
            nodes.get(i).left=null;
        }
        try{
            nodes.getLast().right=null;
            nodes.getLast().left=null;
        }catch(Exception E){}
    }
}