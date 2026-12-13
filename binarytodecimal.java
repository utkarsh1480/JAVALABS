
public class binarytodecimal {
    public static void decTobin(int n) {
        int pow = 0;
        int Binnum =0;
        while (n > 0) {
            int r = n%2;
            Binnum = Binnum + (int)Math.pow(10, pow) * r;
            pow++;
            n = n/2;
        }
        System.out.println(Binnum);
    }
    public static int conversion(int n) {
        int pow=0;
        int decimal =0;
        while (n>0) {
            int ld = n%10;
           decimal+=(ld*Math.pow(2, pow));
           n = n/10;
           pow++;
        }
       return decimal;
    }
    public static void main(String[] args) {
        int n = 101;
     System.out.println(conversion(n)); 
     decTobin(5);
    }
}
