import java.util.Scanner;

public class codechef {
    public static void main(String[] args) throws java.lang.Exception {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt(); // Number of test cases
        
        for (int i = 0; i < T; i++) {
            int count1 = 0; // Count for "START38"
            int count2 = 0; // Count for other strings
            int N = sc.nextInt(); // Number of strings in this test case
            
            for (int j = 0; j < N; j++) {
                String inputString = sc.next(); // Read the string
                
                // Use .equals() to compare strings
                if (inputString.equals("START38")) {
                    count1++;
                } else {
                    count2++;
                }
            }
            // Output the counts
            System.out.println(count1 + " " + count2);
        } sc.close(); // Close the scanner
    }
}