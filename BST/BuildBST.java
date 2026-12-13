public class BuildBST{
    static class Node{
        int data;
        Node left;
        Node right;

            Node(int data){
            this.data = data;
            
        }
    }
    public static Node Insert(Node root , int val) {
  if(root == null){
    root = new Node(val);
    // System.out.println(root.data);
    return root;
  }
if(root.data > val){
    root.left = Insert(root.left, val);
} else{
    root.right = Insert(root.right, val);
}
return root;

    }
    public static void Inorder(Node root){
        if(root == null){
            return;
        }
        Inorder(root.left);
        System.out.print(root.data + " ");
        Inorder(root.right);
    }
public static boolean Search(Node root, int k){
   if(root == null){
    return false;
   }
   if(root.data == k){
    return true;
    }
   if(root.data > k){
    return Search(root.left, k);
   }
   else{
    return Search(root.right, k);
   }
    }
    public static void main(String[] args) {
        Node root = null;
        int arr[] = {10, 5, 20, 3, 7,
            15, 25};
 for(int i = 0; i< arr.length; i++){
    root = Insert(root, arr[i]);
    System.out.println(root.data);
 }
    // Inorder(root);
    // if(Search(root, 50)){
    //     System.out.println("Element is present");
    // } else{
    //     System.out.println("Element is not present");
    // }

    }

}