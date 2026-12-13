public class ImplementArray {

  static class Stack{
       int[] arr;
       int capacity;
       int top;
       Stack(int n){
        this.capacity = n;
        this.arr = new int[capacity];
        this.top = -1;
       }
       public boolean isEmpty(){
        return top == -1;
       }
       public int size(){
        return top+1;
       }

       public void push(int data){
        if(size() == capacity){
            System.out.println("Stack Overflow");
            return;
        }
        top = top+1;
        arr[top]= data;
       }

       public int pop(){
        if(isEmpty()){
            System.out.println("UnderFlow");
            return -1;
        }
            int val = arr[top];
            top = top-1;
            return val;
       }
     public int peek(){
        return arr[top];
     }
    }

    public static void main(String[] args) {
        Stack st = new Stack(3);
        st.push(5);
        st.push(6);
        System.out.println(st.peek());
        
    }
}