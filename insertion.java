import java.util.*;

public class insertion {
    
    public static void selectionSort(int a[]) {
        for(int i =0; i<a.length; i++){
            int largest = Integer.MAX_VALUE;
            for(int j = i+1; j< a.length-1; j++) {
           if(largest > a[i]){
            largest = a[i];
           }
          
            }
            System.out.println(largest);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of array");
        int n = sc.nextInt();
        int a[] = new int[n];
        System.err.println("Enter the element of array");
        for(int i =0; i<n; i++) {
            a[i] = sc.nextInt();
        }
        for(int i = 0; i<n; i++) {
            for(int j =0; j<n-1-i; j++) {
                if(a[j]>a[j+1]) {
                    int temp = a[j];
                    a[j] = a[j+1];
                    a[j+1] = temp;
                }

            }
        }
        for(int i =0; i<n; i++) {
          System.out.println(a[i]);
        }
        selectionSort(a);
    }
}