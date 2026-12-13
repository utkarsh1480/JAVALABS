import java.util.*;

public class largestelement {
    public static int largest_element(int matrix[][]) {
        int large = Integer.MIN_VALUE;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (large < matrix[i][j]) {
                    large = matrix[i][j];
                }
            }
        }
        return large;
    }

    public static void main(String[] args) {
        int matrix[][] = new int[3][3];
        System.out.println("Enter the element of array");
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println("  ");
        }
        System.out.println("Enter element you want to find");
        int largest = largest_element(matrix);
        System.out.println(largest);
    }
}
