import java.util.LinkedList;
import java.util.Queue;
public class Binarytree{

    static class Node{
        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }
    static class BinarytreeB{
        static int idx = -1;
        public static Node Buildtree(int nodea []) {
            idx++;
            if (idx >= nodea.length || nodea[idx] == -1) {
                return null;
                }
                Node newNode = new Node(nodea[idx]);
                newNode.left = Buildtree(nodea);
                newNode.right = Buildtree(nodea);
                return newNode;

        }

    }
    public static void preorder(Node root) {
        if (root == null) {
            System.out.println(-1);
            return;
            }
            System.out.println(root.data);
            preorder(root.left);
            preorder(root.right);

    }
    public static void Inorder(Node root) {
        if (root == null) {
            return ;
        }
        Inorder(root.left);
        System.out.println(root.data);
        Inorder(root.right);

    }
    public static void postorder(Node root){
        if(root==null){
            return;
            }
            postorder(root.left);
            postorder(root.right);
            System.out.println(root.data);
    }
    public static void LevelOrder(Node root){
        if(root == null) {
            return;
        }
        Queue<Node> q = new LinkedList<>();
        q.add(root);
        q.add(null);
       while(!q.isEmpty()) {
        Node currNode = q.remove();
        if(currNode == null) {
            System.out.println();
            if(q.isEmpty()) {
                break;
            } else {
                q.add(null);
            }

        } else{
            System.out.print(currNode.data + " ");
            if(currNode.left != null) {
                q.add(currNode.left);
            }
            if(currNode.right != null) {
                q.add(currNode.right);
            }
        }
       }
    }
    public static int Height(Node root){
        if(root == null) {
             return 0;
        } 
        int lh = Height(root.left);
        int rh = Height(root.right);
        return Math.max(lh, rh)+1;
        
    }
    public static int Diameter(Node root){
       if(root == null) {
        return 0;
       }
       int ld = Diameter(root.left);
       int rd = Diameter(root.right);
       return (ld+rd)+1;
    }
    public static int MaxDepth(Node root){
    public static void main(String[] args) {
        int nodea[] = { 1,2,4,-1,-1,5,-1,-1,3,-1,6};
        BinarytreeB  tree = new BinarytreeB();
        Node root = tree.Buildtree(nodea);
        // System.out.println("Inorder traversal of the tree is" + root.data);
    //    preorder(root);
    //    Inorder(root);
    //    postorder(root);
      LevelOrder(root);
    }
}