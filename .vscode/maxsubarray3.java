public class maxsubarray3 {
    public static void max_sum(int arr[]) {
        int Ms = Integer.MIN_VALUE;
        int Cs = 0;
        for(int i =0; i < arr.length; i++) {
             Cs = Cs+ arr[i];
             if(Cs < 0){
                Cs = 0;
             } 
            Ms = Math.max(Cs, Ms);
             
        }
        System.out.println("The max sum is"+Ms);

    }
     public static void main(String[] args) {
      
        int arr[] = {-2,-3,4,-1,-2,1,5,-3};
 max_sum(arr);
     
     }
    
}
