import java.util.*;
public class insert {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of array");
        int N = sc.nextInt();
        int arr[] = new int[N+1];
        for(int i = 0; i<N; i++) {
            arr[i] = sc.nextInt();
        }
         System.out.println("Enter position");
        int X = sc.nextInt();
        System.out.println("Enter element");
        int Y = sc.nextInt();
        for(int i = N-1; i>=X-1; i--) {
            arr[i+1] = arr[i];
        }
        arr[X] = Y;
        for(int i =0; i<=N; i++) {
            System.out.println(arr[i]);
        }
    }
}