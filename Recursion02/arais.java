public class arais {
    public static void main(String[] args) {
       int result = printArray(2, 5);
       System.out.println(result);
    }
//

    public static int printArray(int m, int n) {
        if (n == 0) {
            return 1;
        }
        int ans = printArray(m, n/2);
        if(n %2 ==0){
            ans*=ans;
            System.out.println("Even: " + ans + " " + n);
        } else{
            ans = m*(ans*ans);
            System.out.println("Odd: " + ans + " " + n);
        }
       return ans;
    }
}
