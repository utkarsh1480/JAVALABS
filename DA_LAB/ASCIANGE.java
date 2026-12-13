package DA_LAB;

import java.util.*;

public class ASCIANGE {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int count = 0;

        int k = sc.nextInt();
        sc.nextLine(); 
        String str = sc.nextLine();
        int N = sc.nextInt();
        int M = sc.nextInt();

        for(int i = 0; i < Math.min(k, str.length()); i++) {
            int asci = str.charAt(i);
            // System.out.println(asci);
            if(asci >= N && asci <= M){
                count++;
            }
        }

        System.out.println(count);
    }
}
