public class QueueLinkedlist {
    static class Node{
        int data;   
        Node next;
        public Node(int data){
            this.data = data;
            this.next = null;
            }
        }
    static class QueueB{
        
                static Node head;
                static Node tail;
            
                public static boolean isEmpty() {
                    return head == null;
                }
                public void Insert(int val) {
                    Node newNode = new Node(val);
                    if (head == null) {
                        head = newNode;
                        tail = newNode;
                        } else {
                            tail.next = newNode;    
                            tail = newNode;
                }

    }
     public static int Remove() {
       if(isEmpty()) {
        return -1;
       }
       int result = head.data;
       if(head == tail) {
        tail = head = null;
       } else {
        head = head.next;
       }
     
       return result;
    }
}

    public static void main(String[] args) {
        QueueB q = new QueueB();
        q.Insert(1);
        q.Insert(2);
        q.Insert(3);
        System.out.println(q.Remove());
        System.out.println(q.Remove());
        System.out.println(q.Remove());
    }
}
