
import java.util.ArrayList;

public class tableList {
    public static void main(String[] args) {
        // Create a table
        ArrayList<ArrayList<Integer>> main = new ArrayList<>();

        ArrayList<Integer> list1 = new ArrayList<>();
        ArrayList<Integer> list2 = new ArrayList<>();
        ArrayList<Integer> list3 = new ArrayList<>();
        for(int i = 0; i< 5; i++) {
            list1.add(i);
            list2.add(i*2);
            list3.add(i*3);
        }
        main.add(list1);
        main.add(list2);
        main.add(list3);
        System.out.println(main);
        
    }
}
