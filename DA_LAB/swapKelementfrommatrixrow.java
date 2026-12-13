package DA_LAB;

import java.util.Scanner;

public class swapKelementfrommatrixrow {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
        int M = sc.nextInt();  
        int N = sc.nextInt();   
        int k = sc.nextInt();
        int[][] arr = new int[N][M];
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        
        for (int i = 0; i < N/2; i++) {
            for(int j = 0; j<k; j++) {
                int temp = arr[i][M-k+j];
                arr[i][M-k+j] = arr[N-i-1][j];
                arr[N-i-1][j] = temp;
            }
            
        }
        
           
       
     for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}
    
    
