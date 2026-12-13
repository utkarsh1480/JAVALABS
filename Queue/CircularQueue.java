public class CircularQueue {
   
        static class Queue{
            static int arr[];
            static int size;
            static int rear;
            static int front ;
    
         Queue(int n ) {
            arr = new int[n];
            rear = -1;
            front = -1;
            size = n;
            }
         public static  boolean isEmpty(){
            return rear == -1;
         }
         public static boolean isFull() {
            return (rear +1) % size == front;
         }
           
         public void  Insert(int val) {
           if(isFull()) {
            System.out.println("Overflow");
            return;
           }
              if(isEmpty()) {
                front = rear = 0;
              }
           else {
            rear = (rear+1) % size;
            
           }
           arr[rear] = val;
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
        int result = arr[front]; 
        if(rear == front) {
            front = rear = -1;
        } else{
            front = (front +1) % size;
        }
         
         return result;
      }
      public static int Peek() {
        if(isEmpty()) {
            return -1;
        }
        return arr[front];
      }
     
      
        }

        public static void main(String[] args) {
            int n = 6;
           Queue Q = new Queue(n);
           Q.Insert(1);
           Q.Insert(2);
           Q.Insert(3);
           System.out.println(Q.Remove());
           Q.Insert(4);
           System.out.println(Q.Remove());
           Q.Insert(5);
            
    while(!Q.isEmpty()) {
        System.out.println(Q.Peek());
          Q.Remove();
    }
        }
    
}
