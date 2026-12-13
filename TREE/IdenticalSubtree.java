public class IdenticalSubtree {

  static   class Node{
        int val;
        Node left;
        Node right;
        public Node(int val){
            this.val = val;
            this.left = null;
            this.right = null;
            }
    }
    public static boolean isIdentical(Node root1, Node root2){
        if(root1 == null && root2 == null){
            return true;
            }  else if(root1 == null || root2 == null || root1.val != root2.val) {
                return false;
            }
            if(!isIdentical(root1.left, root2.left)) {
                return false;
            }
            if(!isIdentical(root1.right, root2.right)) {
                return false;   
                }
                return true;
        }
                
    public static boolean isSubtree(Node root , Node subroot){
        if(root == null ){
            
                return false;
            }
        if(root.val == subroot.val) {
            if(isIdentical(root, subroot)) {
           return true;
            }
        }
      return  isSubtree(root.left, subroot)|| isSubtree(root.right, subroot);
    }
    
    public static void Kthlevel(Node root, int k, int level) {
        int sum;
        if(root == null) {
            return;
        }
        
        if(k == level) {
           System.out.println(root.val); 
           
           System.out.println(sum);
           return;
        }

        Kthlevel(root.left, k,level+1);

        Kthlevel(root.right , k, level+1);
    }


                                                                 // Path         
    public static Node Lca(Node root, int n1, int n2) {
       if(root == null || root.val == n1 || root.val == n2) {
        return root;
       }
       Node leftlca = Lca(root.left, n1, n2);
       Node rightlca = Lca(root.right, n1, n2);

       if(leftlca == null) {
        return rightlca;
       }    
        if(rightlca == null) {
            return leftlca;
        }
        return root;
    }
    public static int MinDistace(Node root, int n1, int n2){
        Node lca = Lca(root , n1, n2);
        if(root == nulll) {
            retrun -1;
        }
        if(root.val == n1 || root.val == n2) {
            return 0;
        }
        int leftdis = MinDistance(root, n1, n2);
        int rightdis = MinDistance(root, n1, n2);
        
    }
    public static int KthAnsestor(Node root , int n, int k) {
        if(root == null){
            return -1;
        }
        if(root.val == n) {
            return 0;
        }
        int leftans= KthAnsestor(root.left,n, k);
        int rightans = KthAnsestor(root.right,n, k);
        if(leftans == -1 && rightans == -1) {
            return -1; 
            }
            int max = Math.max(leftans, rightans);
            if(max+1 == k) {
                System.out.println(root.val);
            }
            return max+1;
    }
    public static Node   Sumtree(Node root ) {
        if(root == null){
           return 0;
        }
        int leftsum = Sumtree(root.left);
        int  rightsum = Sumtree(root.right);
        Node data = root.val;
        root.val = leftsum + rightsum;
        return data;
    }
   public static void main(String[] args) {
    Node root = new Node(1);
    root.left = new Node(2);    
    root.right = new Node(3);
    root.left.left = new Node(4);
    root.left.right = new Node(5);
    root.right.left = new Node(6);
    root.right.right = new Node(7);
//     Node subroot = new Node(2);
//    subroot.left = new Node(4);
//    subroot.right = new Node(8);
//    System.out.println(isSubtree(root, subroot));
// int k =3;
// int level = 1;
// Kthlevel(root, k, level);
int n1 = 4; 
int n2 = 5;
int k = 2;
// System.out.p rintln(Lca(root, n1, n2).val);
//     // System.out.println(root.val +"'" + subroot.val);
    //  System.out.println(root.val + " " + subroot.val);
KthAnsestor(root, n2, k);

   } 
}
