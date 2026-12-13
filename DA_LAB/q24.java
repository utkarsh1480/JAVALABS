package DA_LAB;
import java.util.*;
public class q24 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int M = sc.nextInt();
        int[][] arr = new int[N][M];
        for(int i=0; i<N; i++) {
     for(int j=0; j<M; j++) {
                 arr[i][j] = sc.nextInt();
            }
        }
        for(int i=1; i<N-2; i++) {
            for(int j = 1; j<M-2; j++) {
                System.out.print(arr[i][j] );
            }

    }
}
}
