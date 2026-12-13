public class PreorderTraversal {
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
    static class Treversal{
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
}
