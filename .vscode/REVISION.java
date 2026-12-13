import java.util.*;
public class REVISION {
    public static int binarySearch(int number[], int key) {
        int start    = 0;
        int end = number.length-1;
        while (start<=end) {
            int mid = (start+end)/2;
            if(number[mid]<key) {
                start = start+1;
            } else if(number[mid]>key) {
                   end = mid -1;
            } else {
                return mid;
            }
        }
         return -1;
    }
public static void main(String[] args) {
    int key = 1  0;
    int number[] = {1,4,6,8,10,12,14,18,20};
    int res = binarySearch(number , key);
    System.out.println(res);
    
} 
       }
    

  