import java.util.*;
public class swaping {
  public static int binomial( int a ) {
       int count = 1;
   for(int i =1; i<=a; i++) {
       count = count*i;
   }
   return count;
  }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number");
        int n = sc.nextInt();
        System.out.println("Enter r");
        int r = sc.nextInt();

       int  res = binomial(n)/(binomial(r)* binomial(n-r));

       System.out.println("The coefficient is " + res );
    }
}
