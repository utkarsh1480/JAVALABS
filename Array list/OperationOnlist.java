import java.util.ArrayList;
import java.util.Collections;
public class OperationOnlist{
    public static void main(String[] args) {
    ArrayList<Integer> list = new ArrayList<>();
    list.add(2);
    list.add(2);
    list.add(7);
    list.add(4);
    list.add(5);
    list.add(6);
    // int max = Integer.MIN_VALUE;
    // for(int i = 0; i<list.size(); i++){
    //     if(list.get(i)>max){
    //         max = list.get(i);
    //     }
    // }
    // System.out.println(max);
    // Swap

    // int temp = 0; 
    // int a  = list.get(1);
    // int b = list.get(2);
    // // temp = a;
    // // a = b;
    // // b = temp;
    // list.set(1, b);
    // list.set(3, a);
    // System.out.println(list);
    // Sorting  
    Collections.sort(list);
    System.out.println(list);
    
    
    // System.out.println(list);    
    // int elament = list.get(2);
    // System.out.println(elament);
    // list.set(4, 12);
    // System.out.println(list);
    // System.out.println(list.size());
    // for(int i = list.size()-1; i>=0; i--) {
    //     System.out.print(list.get(i) + " ");
    // }
    // System.out.println();
    } 
}