package DA_LAB;

import java.util.ArrayList;

public class swapksuubarray {
    public static void main(String[] args) {

        // ArrarList<Integer> list = new ArrarList<>();
        ArrayList<Integer> list = new ArrayList<Integer>();
        
    int k = 3;
    int arr[] = {1,2,3,4,5,6,7,8,9};
    // int k = 3;
    // int swap = 0;
    //    for(int i = nums.length-1; i>=nums.length-k; i--){
    //     // System.out.println(i);
    //     swap = nums[nums.length-1];
    //     // System.out.println(nums[i]);
    //     for(int j = nums.length-1; j>0; j--){
            
    //      nums[j] = nums[j-1];
    // // System.out.print(nums[j] + " ");
    //     }
    //     nums[0] = swap ;
    //     for(int l = 0; l< nums.length; l++){
    //         System.out.print(nums[l] + " ");
    //     }
    //     System.out.println(" ");
       
    //    } 
    
    for(int i = arr.length-k; i< arr.length; i++){
        list.add(arr[i]);
    }
    for(int i = 0; i< arr.length-k; i++){
        list.add(arr[i]);
    }

    for(int i = 0; i< arr.length; i++){
     System.out.println(list.get(i) + " ");
    }
}
}
