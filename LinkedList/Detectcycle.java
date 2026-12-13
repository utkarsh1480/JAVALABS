public class Detectcycle {
    class Node{
        int data;
        Node next;
        public Node(int data) {
          this.data = data;
          next = null ;
        }
    }

     public static Node head;
     public static Node tail;

     public void addfirst( int data) {
        Node newNode = new Node(data);
        if(head == null) {
           head = newNode;
           tail = newNode;
           return;
        }
        newNode.next = head;
        head = newNode;
     }

     public void Print() {
        Node temp = head;
        while(temp != null) {
            System.out.print(temp.data + "->");
            temp = temp.next;
        }
        System.out.println("");
     }
    public static void main(String [] args) {
     Detectcycle list = new Detectcycle();
     list.addfirst(1);
     list.addfirst(2);
     list.addfirst(3);
     list.addfirst(4);
     list.addfirst(5);
     list.addfirst(6);
     list.addfirst(7);
     list.addfirst(8);
     list.addfirst(9);
     list.Print();
    }
}
