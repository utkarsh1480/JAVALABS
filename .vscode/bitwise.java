public class bitwise {

    // public static void oddNumber(int n) {
    //     int binNum =0;
    //     int pow =0;
    //     // while(n>0){
    //       int r = n%2;
    //       if(r == 1) {
    //         System.out.println("Odd number");

    //     //   }
    //     //   binNum+=(r*(Math.pow(10, pow)));
    //     //   pow++;
    //     //   n = n/2;
    //     } else {
    //         System.out.println("not odd");
    //     }
    //     // if()
    // }
    public static int getI(int n , int i) {
        int bitMask = 1<<i;
        if( (n & bitMask) == 0) {
           return 0;
        } else {
           return 1;
        }
    }

    public static int setIth(int n, int i) {
        int bitMask = 1<<i;
        return n | bitMask;
       
    }
    public static int clearIthbit(int n , int i) {
        int bitMask = ~(1<<i);
        return n & bitMask;
    }
    public static int cleatIbit(int n, int i) {
        int bitMask = (~0)<< i;
        return n & bitMask;
      
    }

    public static int setCount(int n ) {
        int count = 0;
        while(n>0) {
            int r = n%2;
            if(r == 1) {
                count++;
            }
            n = n/2;
        }
        return count;
    }
    public static int setCountM2(int n ) {
        int count = 0;
        while(n>0) {
            int bitMask = 1;
            if((n & bitMask) == 1) {
                count++;
            }

           
        }
        return count;
    }
    //    leet code
    class Solution {
       
    }





    // palendrom string
    public static boolean isPalindrom(String s) {
        int beg =0; 
        
    }
    public static void main(String[] args) {
        // System.out.println( 6>>1);
        int n =1;
        // int i =  2;
        // System.out.println(1<<10);
        // // int r = n%2;
        // // if((1 & r) == 1) {
        // //     System.out.println("odd");
        // // } else {
        // //     System.out.println("even");
        // // }
        
        // System.out.println(getI(n,i));
        // // oddNumber(5);
        // System.out.println(setIth(n,i));
        // System.out.println(clearIthbit(n, i));
        // System.out.println(clearIthbit(n, i));
        System.out.println(setCountM2(n));

    }
}
 