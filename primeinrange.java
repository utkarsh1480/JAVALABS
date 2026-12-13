public class primeinrange {
    public static void primeRange(int n) { 
      for(int i = 2; i<n-1; i++) {
        if(n%i !=0) {
            System.out.println(i);
        }
      }
    }
    public static void main(String[] args) {
        int n = 10;
        primeRange(n);
    }
}
