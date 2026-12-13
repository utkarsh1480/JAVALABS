public class primenumber2 {
    public static boolean isPrime(int n) {
        if(n == 2) {
            return true;
        }
      boolean isPrime = true;
        for(int i = 2; i<n-1; i++) {
            if(n%i ==0) {
          isPrime = false;
            }
            
        }
        return  isPrime;
    }
    public static void primeRange(int n) { 
        for(int i = 2; i<=n-1; i++) {
            if(isPrime(i) == true) {
                System.out.println(i);
            }
        }
    }
    public static void main(String[] args) {
        int n =20;
        // System.out.println(isPrime(n));
        primeRange(n);
    }

}
