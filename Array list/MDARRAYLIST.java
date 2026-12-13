import java.util.ArrayList;

public class MDARRAYLIST {
    public static void main(String [] args) {
        ArrayList<ArrayList<Integer>> main = new ArrayList<>();

        ArrayList<Integer> arr = new ArrayList<>();
        arr.add(1);
        arr.add(2);
        arr.add(3);
        main.add(arr);
        ArrayList<Integer> list = new ArrayList<>();
        list.add(4);
        list.add(5);
        list.add(6);
        main.add(list);
        for(int i = 0; i<main.size(); i++) {
            ArrayList<Integer> mainList = main.get(i);
            for(int j = 0; j<mainList.size(); j++) {
                System.out.print(mainList.get(j) +" ");
            }
            System.out.println();
        }
        System.out.println(main);
        
    }
}
