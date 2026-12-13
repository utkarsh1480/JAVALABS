import java.util.*;
public class NextGreater {
    public static void main(String[] args) {
    int arr[] = {6,8, 0,1,3};
    Stack<Integer> max = new Stack<>();
    int nextGreater[] = new int[arr.length];

    for(int i = arr.length-1; i>=0; i--) {
        while( !max.isEmpty() && arr[max.peek()] < arr[i] ) {
                max.pop();
        }
        if(max.isEmpty()) {
            nextGreater[i] = -1;
        }
        else {
            nextGreater[i] = arr[max.peek()];
        }
        max.push(i);
    }
    for(int i = 0; i< arr.length; i++) {
        System.out.println(nextGreater[i]);
    }
    }
}
