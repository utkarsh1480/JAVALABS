
public class revision {
    class Node {
        int data;
        Node next;

        public Node(int newData) {
            data = newData;
            next = null;
        }
        
    }
    public static Node head;
    public static Node tail;
    //add At begning of linkedlist
    public void addFirst(int data) {
        Node newNode = new Node( data);
        if(head == null) {
            head = newNode;
            tail = newNode;
            return;
        }
        newNode.next = head;
        head = newNode;
    }
    public void print() {
   Node temp = head;
   while(temp!= null) {
    System.out.print(temp.data);
    temp = temp.next;
   }
    System.out.println();
    }

    public static void main(String[] args) {
    revision list = new revision();
     list.addFirst(1);
     list.addFirst(2);
     list.addFirst(3);
     list.print();
}
}
