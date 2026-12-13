import java.util.ArrayList;
public class stacks {
  static class Node  {
    int data;
    Node next;
     Node(int data) {
      this.data = data;
      this.next = null;
    }

  }
  static class Stack{

    // <------------------------------>// ArrayList implementation<-------------------------->
//   static ArrayList<Integer> list = new ArrayList<>();
// public static boolean isEmpty() {
//   return list.size() == 0;
// }
// public void Push(int data) {
//   list.add(data);
// }
// public static int pop() {
//   if(isEmpty()) {
//     return -1;
//   }
//   int val = list.get(list.size()-1);
//   list.remove(list.size()-1);
//   return val;
// }
//     public static int Peek() {
//       if(isEmpty()) {
//         return -1;
//       }
//       return list.get(list.size()-1);
//     }
    //  <---------------------------->LinkedList implementation <----------------------------------------------->
  static Node head = null;
public static boolean isEmpty() {
    return  head == null;
}
public static void Push(int data) {
  Node newNode = new  Node(data);
  if( isEmpty()) {
    head = newNode;
    return;
  }
  newNode.next = head;
  head = newNode;
}
public static int Pop() {
  if( isEmpty()) {
    return -1;
  }
  int top = head.data;
  head = head.next;
  return top;
}
public static int Peek() {
  if( isEmpty()) {
    return -1;
  }
  return head.data;
}
  }
    public static void main(String[] args) {
        Stack s = new Stack();

    //     s.Push(1);
    //     s.Push(2);
    //     s.Push(3);
    //     s.Push(4);
    //  while( !s.isEmpty() ) {
    //   System.out.println(s.Peek());
    //    s.pop();
    //<------------------------------> LinkedListImplementation <------------------------------------------------->
    
  s.Push(1);
  s.Push(2);
  s.Push(3); 
  s.Push(4);
  s.Push(5);
  while( !s.isEmpty()) {
    System.out.println(s.Peek());
    s.Pop();
  // Also Implement using Java collection frame work

     }
    }
}