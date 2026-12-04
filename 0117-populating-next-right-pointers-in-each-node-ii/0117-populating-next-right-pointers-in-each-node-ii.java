/*
// Definition for a Node.
class Node {
    public int val;
    public Node left;
    public Node right;
    public Node next;

    public Node() {}
    
    public Node(int _val) {
        val = _val;
    }

    public Node(int _val, Node _left, Node _right, Node _next) {
        val = _val;
        left = _left;
        right = _right;
        next = _next;
    }
};
*/

class Solution {
    ArrayList<ArrayList<Node>> AL = new ArrayList();

    public void BFS(Node root) {
        Queue<Node> Q = new ArrayDeque();
        Q.add(root);
        while (!Q.isEmpty()) {
            int len = Q.size();
            ArrayList<Node> temp = new ArrayList();
            for (int i = 0; i < len; i++) {
                Node node = Q.poll();
                temp.add(node);
                if (node.left != null)
                    Q.add(node.left);
                if (node.right != null)
                    Q.add(node.right);
            }
            AL.add(temp);
        }
    }

    public Node connect(Node root) {
        if(root==null) return root;
        BFS(root);
        for(int i=0;i<AL.size();i++){
            for(int j=0;j<AL.get(i).size()-1;j++){
                AL.get(i).get(j).next=AL.get(i).get(j+1);
            }
            AL.get(i).getLast().next=null;
        }
        return root;
    }
}