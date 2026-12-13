import java.util.*;
public class PushBottom {
     public static void PushBotom(Stack<Integer> s, int data) {
       if( s.isEmpty()) {
        s.push(data);
        return;
       }

        int val = s.pop();
        PushBotom(s , data);
        s.push(val);
     }
    public static void main(String[] args) {
        Stack<Integer> s = new Stack<>();
        s.push(1);
        s.push(2);
        s.push(3);
        s.push(4);
        PushBotom(s, 5);
        while( !s.isEmpty()) {
          System.err.println(s.pop());
        }
    }
}
