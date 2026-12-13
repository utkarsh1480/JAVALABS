
public class Gcd {
     public static int gcd(int a, int b) {

        if(b == 0) {
            return a;
        }

        return gcd(b, a % b);
    }

    public static void main(String[] args) {

        System.out.println(gcd(4,6));   // 2
        System.out.println(gcd(12,8));  // 4
    }
}
