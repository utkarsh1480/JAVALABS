import java.util.*;
public class largestnumber {

    public static int largenumber( int arr[]) {
            int large = Integer.MAX_VALUE;
           for(int i=0;i<arr.length; i++){
            if(arr[i] < large ) {
                large = arr[i];
            }
           
    }
    return large;
    }

    public static int binarySearch(int arr[] , int element) {
        int beg =0;
        int end = arr.length-1;
        int mid = (beg+end)/2;

       
        for(int i =0; i<arr.length; i++) {
            if(arr[mid] == element ) {
                System.out.println("elewment found");
                return arr[mid]; 
               
            } 
            else if(arr[mid]  > element) {
                end = mid-1;
                mid = (beg+end)/2;
            } 
            else {
                beg = mid+1;
                mid = (beg+end)/2;
            }
        }
        return -1;
    }
     

    public static void reverseArray(int arr[]) {
        int beg = 0;
        int end = arr.length-1;
        while(beg < end) {
            int temp = arr[beg];
             arr[beg] = arr[end];
             arr[end] = temp;
             beg++;
             end--;
        }
        
    }

    public static void pairofARRAY(int arr[]) {
       for(int i =0; i<arr.length; i++) {
        for(int j =i; j<arr.length-1; j++) {
            System.out.println(arr[i] + " " + arr[j+1]);
        }
       }
    }

    public static void subArray(int arr[]) {
        int prefix[] = new int[arr.length];
         prefix[0] = arr[0];
         int large = Integer.MIN_VALUE;
         int sum = 0;
        for(int i = 1; i<arr.length; i++) {
            prefix[i] = prefix[i-1] + arr[i];
        }
        for(int i =0; i<arr.length; i++) {
            int beg = i; 
            for(int j =i; j<arr.length; j++) {
                int end = j;
                sum =  beg = 0 ? prefix[end] : prefix[end] - prefix[statr-1];
           
  if(large< prefix[])
                // for(int k = beg; k<=end; k++) {beg 
                //     // System.out.print(arr[k]);
                //     sum = sum+arr[k];
                // }
                // System.out.println(sum);
            }

        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int arr[] = new int[5];
        for(int i = 0; i<5; i++) {
            arr[i] = sc.nextInt();
        }
        
        // System.out.println(largenumber(arr));
        //  int element = 5;
        //  System.out.println(binarySearch( arr, element));
        //  reverseArray(arr);
        //  for(int i =0; i<arr.length; i++) {
        //       System.out.println(arr[i]);
        //  }

        // pair of array

        // pairofARRAY(arr);
        subArray(arr);
    }
    }
