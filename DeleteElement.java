import java.til.*;

public class DeleteElement {
    ublic static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the size of array");
    int n = sc.nextInt();
    System.out.println("Enter the elements of the array");
    int arr[] = new int[n];
    for(int i = 0; i<n; i++) {
        arr[i] = sc.nextInt();
    }
    System.out.println("Enter the element to delete");
    int num = sc.nextInt();
    int index = -1;
    for(int i = 0; i<n; i++) {
        if(arr[i] == num) {
            index = i;
            break;
        }
    }
    if(index == -1) {
        System.out.println("Element not found in the array");
    } else {
       
        for(int i = index; i<n-1; i++) {
            arr[i] = arr[i+1];
        }
        System.out.println("Updated array:");
           for(int i = 0; i<n-1; i++) {
               System.out.print(arr[i] + " ");
        }
    }
   }
}
