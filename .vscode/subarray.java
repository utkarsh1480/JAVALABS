public class subarray {
    public static void subArray(int number[]) {
       
        int largest = Integer.MIN_VALUE;
       
        for(int i = 0; i<number.length; i++ ) {
            int start = i;
            int ts = 0; 
            for(int j = i; j<number.length; j++ ){
                int end = j;
                ts = number[j]+ ts;
                for(int k = start; k<=end; k++) {
                    System.out.print(number[k]);
                  
                   
                }
               System.out.print("  "+"The sum is" + ts);
               if(largest<ts) {
                largest = ts;
               }

                System.out.println();
            } 
            System.out.println();
        }
        System.out.println(largest);
    }
    public static void main(String[] args) {
        int number[] = {1,-2,6,-1,3};
        subArray(number);
    }
}
