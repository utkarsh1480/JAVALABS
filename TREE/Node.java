
public class Node{
     int data;
     Node left;
     Node right;

     Node(int data){
        this.data = data;
        this.left = null;
        this.right = null;
     }
}
static idx = -1;

public class createTree{

public static Node BuildTree(int Nodes[]) {
    idx++;
    if(Nodes[idx] == -1){
        return null;
    }
    Node newNode = new Node(Nodes[idx]);
    new Node.left(BuildTree(Nodes));
    new Node.right(BuildTree(Nodes));
    return newNode;
}
    public static void main(String args[]){
    
    int Nodes = [1,2,4,-1,-1,3,-1];
    B

    }
}