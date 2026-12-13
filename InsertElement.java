import java.util.*;

public class InsertElement {
   public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the size of array");
    int n = sc.nextInt();
    System.out.println("Enter the position to insert");
    int pos = sc.nextInt();
    System.out.println("Enter the element to insert");
    int num = sc.nextInt();
    System.out.println("Enter the elements of the array");
    
    int arr[] = new int[n+1];
    
    for(int i = 0; i<n; i++) {
        arr[i] = sc.nextInt();
    }
    
    
    for(int i = n-1; i>=pos-1; i--) {
        arr[i+1] = arr[i];
    }
    
    arr[pos-1] = num;
    
    
    for(int i = 0; i<=n; i++) {
        System.out.print(arr[i] + " ");
    }
   }
}