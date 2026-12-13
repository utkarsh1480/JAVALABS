public class subarray2 {
    public static void main(String[] args) {
        int largest = Integer.MIN_VALUE;
        int arr[] = {2,4,6,8,10,12};
    for(int i = 0; i<arr.length; i++){
       
        for(int j = i; j<arr.length; j++) {
            int ts = 0;
            for(int k = i; k<=j; k++) {
               
                ts = arr[k]+ts;
            }
           System.out.println(ts);
           if(largest< ts) {
            largest = ts;
           }
            System.err.println();
            } 
        }
        System.out.print("The largest sum is"+largest);
    
    }
}
    
   
  