
import java.util.*;
public class promotion {

    public static int calculat_product(int a , int b) {
        return a*b;
    }
    public static int calculate_factorial(int a) {
        int factorial = 1;
        for(int i = 1; i<=a; i++) {
            factorial = factorial*i;
        }
        return factorial;
        
    }
    public static void main(String[] args) {
    // calculator
    Scanner sc = new Scanner(System.in);
    // System.out.println("enter a");
    // int a = sc.nextInt();
    // System.out.println("enter b");
    // int b = sc.nextInt();
    // System.out.println("enter operator");
    // char operator = sc.next().charAt(0);
    // switch (operator) {
    //     case '+': System.out.println(a+b);
    //         break;
    //         case '-': System.out.println(a-b);
    //         break;
    //         case '*': System.out.println(a*b);
    //         break;
    //         case '/': System.out.println(a/b);
    //         break;
    //         case '%': System.out.println(a%b);
    //         break;
    //     default:
    //         throw new AssertionError();
    // }

        // leapyear
        // int year = sc.nextInt();
        // String result = (year%4 == 0 && year%100 !=0) || (year%400==0) ?  "leapyear" : "not ";
        // System.out.println(result);
        // int n = sc.nextInt();
        // int count  = 0;
        // for(int i =1; i<=n; i++) {
        //    count = count+i;
        // }
        // System.out.println(count);

        int n = 6;
        int r = 4;
        //  int result = calculat_product(a , b);
        //  System.out.println(result);
        // System.out.println(calculate_factorial(n));
        int binomial  = calculate_factorial(n)/((calculate_factorial(n-r))* calculate_factorial(r));
        System.out.println(binomial);

}

    }



    