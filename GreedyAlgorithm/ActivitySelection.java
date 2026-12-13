
package GreedyAlgorithm;
import java.util.*;
import java.util.ArrayList;

public class ActivitySelection {
    public static void main(String[] args) {
        int start[] = {12,12,20};
        int end[] = { 20,25,30};
        int maxact = 0;
        ArrayList<Integer> ans = new ArrayList<>();
        maxact =1;
        ans.add(0);
        int lastact = end[0];
        for(int i = 1; i<start.length; i++) {
          if(start[i] >= lastact) {
              maxact++;
              lastact = end[i];
              ans.add(i);
          }
        }
        System.out.println(maxact);
        for(int i =0; i<ans.size(); i++) {
          System.out.print("A"+ ans.get(i) + " ");
        }
    }
}
