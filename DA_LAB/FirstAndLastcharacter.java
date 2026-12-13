package DA_LAB;
import java.util.*;

public class FirstAndLastcharacter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        StringBuilder sb = new StringBuilder();

        int N = sc.nextInt();
        int k = sc.nextInt();

        sb.append(str.substring(N, k ));  

        System.out.println(sb.toString());
       
    }
}
