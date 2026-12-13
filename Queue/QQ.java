public class QQ{
    static class Queue{
        static int arr[];
        static int size;
        static int rear;

     Queue(int n ) {
        arr = new int[n];
        rear = -1;
        size = n;
        }
     public static  boolean isEmpty(){
        return rear == -1;
     }
       
     public void  Insert(int val) {
       if(rear == size-1) {
        System.out.println("Overflow");
        return;
       
       }
       else {
        rear = rear+1;
        arr[rear] = val;
       }
     }
  public void Printqueue() {
    for(int i = 0; i<= rear; i++ ) {
        System.out.println(arr[i]);
    }
  }
  public static int Remove() {
    if(isEmpty()) {
        System.out.println("Queue is empty");
        return -1;
    }
    int front = arr[0];    
     for(int j= 0; j<rear; j++) {
        arr[j] = arr[j+1];
     }
     rear--;
     return front;
  }
  
    }
    public static void main(String[] args) {
        int n = 5;
       Queue Q = new Queue(n);
       Q.Insert(5);
       Q.Insert(3);
       Q.Insert(2);

        
       Q.Remove();
        Q.Printqueue();
    }
}