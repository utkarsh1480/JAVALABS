

public class NthFib {
    public static void main(String[] args) {
        int n = 4;
        System.out.println(nthFib(n));
    }
    
    public static int nthFib(int n) {

        
        if (n == 0 || n == 1) {
            return n;
        }
       
        int ans=  nthFib(n - 1) + nthFib(n - 2);
        
        return ans;
}
}
