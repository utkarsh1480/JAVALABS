package DEQUE;
import java.util.*;
public class DequeUsingJCF {
    public static void main(String args[]) {
        Deque<Integer> deque = new LinkedList<>();
         deque.addFirst(1);
         deque.addFirst(2);
         deque.addLast(3);
         deque.addLast(4);
         deque.addFirst(5);
         System.out.println(deque);
         deque.removeFirst();
         System.err.println(deque);
         System.out.println("First Element " + deque.getFirst());
         System.out.println("Last Element " + deque.getLast());
    }
}
