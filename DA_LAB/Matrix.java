package DA_LAB;

import java.util.*;

public class Matrix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int min = Integer.MIN_VALUE;
        int M = sc.nextInt();  
        int N = sc.nextInt();   

        int sum = 0;
        int[][] arr = new int[M][N];
        for (int i = 0; i < M; i++) {
            for (int j = 0; j < N; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        for (int i = 0; i < M; i++) {
            for (int j = 0; j < N; j++) {
                System.out.print(arr[i][j] + " ");
                sum += arr[i][j];
                if(min < arr[i][j]) {
                    min = arr[i][j];
                }
            }
            System.out.println();
        }
        System.out.println("Sum " + sum);
        System.out.println("max " + min);

  
    }
}
