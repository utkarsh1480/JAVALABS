public class doubliLL {
    class Node {
        int data ;
        Node next;
        Node prev;

        public Node(int data) {
            this.data = data;
            this.next = null;
            this.prev = null;
        }
    }
    public static Node head;
    public static Node tail;
    public static int size;

    public void addFirst(int data) {
        Node newNode = new Node(data);
        if(head == null) {
            head = tail = newNode;
            return;
        }
        newNode.next = head;
        head.prev = newNode;
        head = newNode;
    }
    public void print() {
        Node temp = head;
        while(temp != null) {
            System.out.println(temp.data + "->");
            temp = temp.next;
        }
        System.out.println("null");
    }
  public static void main(String[] args) {
    doubliLL dll = new doubliLL();
    dll.addFirst(1);
    dll.addFirst(2);
    dll.addFirst(3);
    dll.print();
  }
}
