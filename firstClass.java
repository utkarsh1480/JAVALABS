

import java.util.Scanner;


public class firstClass {
    public static void main(String args[]) {
        int year = 2345;
        if(year%4==0 && year%400==0) {
            System.out.println("leap year");
        } else {
            System.out.println("Not leap year");
        }
  }
}
