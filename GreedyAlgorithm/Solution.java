package GreedyAlgorithm;
import java.util.*;
public class Solution {
    public static void main(String args[]) {
        String tokens[] = { "2","1","+","3","*"};
         Stack<Integer> s = new Stack<>();
        int ans = 0;
        int val = 0;
        for(int i = 0; i< tokens.length; i++) {
            if( tokens[i] == "+") {
                val = s.pop();
                ans = s.pop() + val;
                s.push(ans);
            } else if( tokens[i] == "-") {
                  val = s.pop();
                ans = s.pop() - val;
                s.push(ans);
            } else if(tokens[i]== "*") {
                 val = s.pop();
                ans = s.pop() * val;
                s.push(ans);
            } else if(tokens[i] == "/") {
                val = s.pop();
                ans = s.pop() / val;
                s.push(ans);
            } else {
                val = Integer.parseInt(tokens[i]);
                s.push(val);
            }
            
        }
        System.out.println(ans);
    }
}