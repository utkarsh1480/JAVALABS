import java.util.*;
public class ContainerWithMostWater {
    public static void main(String[] args) {
       
        int max = Integer.MIN_VALUE;
        ArrayList<Integer> list = new ArrayList<>();
        list.add(1);    
        list.add(8);
        list.add(6);
        list.add(2);
        list.add(5);
        list.add(4);
        list.add(8);
        list.add(3);
        list.add(7); 
        
        for(int i = 0; i<list.size(); i++) {
            int maxWater = 0;
            for(int j = i+1; j<list.size(); j++) {
                 maxWater = Math.min(list.get(i) , list.get(j))*(j-i);
        }
        if(maxWater > max) {
            max = maxWater;
        }
    }
     System.out.println(max);
    }
}
