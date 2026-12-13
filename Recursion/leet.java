public class leet {
    public static boolean aqr(int n) {
    int sqr = 0;
           if(n<=3) {
            return false;
           }
            while(n>0) {
                int a= n%10;
                 sqr+=a*a;
                n = n/10;
            }
           
    }
   public static void main(String[] args) {
    System.out.println(aqr(3)); 
       
   }
}
