import java.util.*;

public class StackusingDeque {
    static class Stack{
        Deque<Integer> d = new LinkedList<>();
        public  void Push(int data){
            d.addLast(data);
        }
        public void pop(){
            if(d.isEmpty()){
                System.out.println("Stack is empty");
                }
                else{
                    d.removeLast();
                    }

        }
        public int peek() {
            if (d.isEmpty()) {
                System.out.println("Stack is empty");
                return -1;
                } else {
                    return d.getLast();
        }
    }
    }
    public static void main(String[] args) {
       Stack s = new Stack();
       s.Push(1);
       s.Push(2);
       s.Push(3);
       while(!s.isEmpty()) {
        System.out.println(s.pop());
       }

    }
}
