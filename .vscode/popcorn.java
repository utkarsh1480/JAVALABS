import java.util.*;

public class popcorn {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int X = sc.nextInt();
        int Y = sc.nextInt();
         int Z = sc.nextInt();
         int cost =  2*X+3*Y;
         int combo = 2*Z+Y;
         int res = Z+X+(2*Y);
         int minCost = Math.min(cost,Math.min(combo,res));
         System.out.println(minCost);
    }
}
