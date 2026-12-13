import java.util.*;
public class QueueUsiStack {
    static class QueueB{
       static  Stack<Integer> a = new Stack<>();
       static Stack<Integer> b = new Stack<>();
       public static boolean isEmpty() {
        return a.isEmpty();
       }
    public static void enqueue(int x){
            while(!a.isEmpty()) {
               b.push(a.pop());

            }
            a.push(x);
            while(!b.isEmpty()) {
                a.push(b.pop());
            }
            }
            public static int Remove() {
                if(a.isEmpty()) {
                    return -1;
            }
            return a.pop();
        }
        public static int peek(){
            if(a.isEmpty()) {
                return -1;
        }
        return a.peek();
        }
    }
    public static void main(String args[]) {
   QueueB q = new QueueB();
    q.enqueue(1);
    q.enqueue(2);
    q.enqueue(3);
   while(!q.isEmpty()) {
    System.out.println(q.peek());
    q.Remove();
   }
    } 
}
