public class Rever {
    // public static void printNumber(int n) {
    //    if(n==0) {
    //     return;
    //    }
    //    printNumber(n-1 );
    //    System.out.println(n);
        

    // }
    // public static int Factorial(int n) {
    //     if(n ==0) {
    //         return 1;
    //     }  else 
    //     return n* Factorial(n-1);
    // }
    // Sum of natural number
    // public static int PrintSum(int n) {
       
    //     if(n == 1) {
    //         return 1;
    //     }
    //     else 
        
    //         return n+PrintSum(n-1);
        
        
    // }
    // sorted array
    // public static boolean isSorted(int arr[] , int i) {
    //     if(i == arr.length-1) {
    //         return true;
    //     }
    //       if(arr[i]  > arr[i+1]) {
    //         return false;
    //       } 
    //       return isSorted(arr, i+1);
    // }
    // first occurance
    // public static int firstOccur(int arr[], int i , int key) {
    //     if(i == arr.length-1) {
    //         return -1;
    //     }
    //     if(arr[i] == key) {
    //         return i;
    //     } else {
    //     return firstOccur(arr , i+1 , key);
    //     }
      
    // }
    // powern x to the power n
    // public static int power(int x , int n) {
    // if(n == 1 ) {
    //     return x;
    // }
    // if(n %2 == 0) {
    //     return power(x*x , n/2);
    // } else {
    //     return x*power(x*x , (n-1)/2);
    // }
    // }
    

    
    public static void main(String[] args) {
        // int n = 5;
        int i = 0;
       int key = 4;
    // System.out.println(Factorial(n));
    //    System.out.println( PrintSum(n));
    int arr[]= {1 ,2, 3, 12 , 7 , 0} ;
    //  System.out.println(isSorted(arr, i)); 
    // System.out.println(firstOccur(arr, i, key));
    System.out.println(power(2, 3));
    }
} 