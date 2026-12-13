package DA_LAB;
import java.util.*;
public class SwapWithImmediateBottom {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int M = sc.nextInt();
        int arr[][] = new int[N][M];
        int n = arr.length;
     
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                arr[i][j] = sc.nextInt();
            }
        }


        for(int i = 0; i< n-1; i++){
            for(int j =0; j< M-1; j++){

            
            // swap
            int temp = arr[i][j];
            arr[i][j] = arr[i+1][j+1];
            arr[i+1][j+1] = temp;
            }
    }
    System.out.println("After swapping with immediate bottom element");
        for(int i = 0; i< N; i++){
            for(int j =0; j< M; j++){
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}
