public class LinkedList{
class Node{
    int data;
    Node next;

    public  Node(int newData) {
     data = newData;
     next = null;

    }

}
  public static Node head;
  public static Node tail;
  public static int size;

  public void addfirst(int data) {
    Node newNode = new Node(data);
    size++;

    if (head == null) {
      head = newNode;
      tail = newNode;
      return;
    } 
    newNode.next = head;
    head = newNode;

  }
  public void addLast(int data) {
    Node newNode = new Node(data);
    size++;
    if(head == null) {
        head = tail = newNode;
        return;
    }
    tail.next = newNode;
    tail = newNode;
  }
  public void print() {
    Node temp = head;
    while(temp !=  null){
       System.out.println(temp.data + "->");
       temp = temp.next;
    }
System.out.println();
  }
 public int RemoveFirst() {
   
    if(size == 0) {
     System.out.print("list is empty");
       return Integer.MIN_VALUE;
    }
    if(size == 1) {
      int val = head.data;
        head = tail = null;
        size = 0;
        return val;
    }
    int val = head.data;
    head = head.next;
    size--;
    return val;
   
 }
 public int RemoveLast() {
   if(size== 0) {
    System.out.println("list is empty");
    return Integer.MIN_VALUE;
   }
   else if(size == 1) {
    int val = head.data;
    head = tail = null;
    size =0;
    return val;
   }
   Node prev = head;
   for(int i = 0; i<size-2; i++) {
    prev = prev.next;
   }
   int val = prev.next.data;
   prev.next = null;
   tail = prev;
   size--;
   return val;  
 }
 public int FindElement(int key) {
  Node temp = head;
   for(int i =0; i<size; i++) {
   if(temp.data == key) {
    return i;
   }
   else {
    temp = temp.next;
   }}
   return -1;
 }

 public int helper(Node head, int key){
  if(head == null ) {
    return -1;
  } else if(head.data == key) {
    return 0;
  }
  int idx = helper(head.next, key);
  if(idx == -1) {
    return -1;
  }
  return idx+1;
 }
 public int RecursiveSearch(int key) {
  return helper(head, key);

 }
 public void Reverse() {
   Node prev = null;
   Node curr = head;
   Node next;
   while(curr!= null) {
    next = curr.next;
    curr.next = prev;
    prev = curr;
    curr = next;
   }
   head = prev;
  }
  public void RemoveElement(int val) {
      int sz = 0;
      Node temp = head;
      while(temp  != null) {
         temp = temp.next;
         sz++;
      }
      if(val ==sz) {
        head = head.next;
        return;
      }
      int i = 1;
      int ToFind = sz - val;
      Node prev = head;
      while(i < ToFind) {
        prev = prev.next;
        i++;
      }
      prev.next = prev.next.next;
      return;
      
  }

 
    public static void main(String[] args) {
        LinkedList list = new LinkedList();
        // list.head = new Node(1);
        // list.head.next = new Node(2);
        
        list.print();
        list.addfirst(1);
        list.print();
        list.addfirst(2);
        list.print();
        list.addLast(3);
        list.print();
        list.addLast(4); 
        list.print();
        // System.out.println(list.size);
        // list.RemoveFirst();
        // list.print();
       
        // list.RemoveLast();
        // list.print();
        // System.out.println(list.size);
        // list.FindElement(3);
        // int val =  list.RecursiveSearch(4);
        // System.out.println(val);
        // list.Reverse();
        // list.print();
        list.RemoveElement(2);
        list.print();
    }

}