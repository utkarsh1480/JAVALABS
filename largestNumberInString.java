public class largestNumberInString {
    public  static String largestOddNumber(String num) {
        int max_value = Integer.MIN_VALUE;
        int number = 0;
        if(Integer.parseInt(num) %2 != 0){
            return num;
        } else{
            
              for(int i = 0; i< num.length(); i++){
                System.out.println(num.charAt(i));
                 number = (int)(num.charAt(i));
                 System.out.println(number);
                if( number %2 !=0){
                    if(max_value < number){
                        max_value = number;
                        System.out.println(max_value);
                    }
                }
              }
           
        }
        return String.valueOf(max_value);
    }
    public static void main(String[] args) {
        String num = "52";
        System.out.println(num.substring(0,1)+ "hello");
        System.out.println(largestOddNumber(num));
      
    }
}
// class Solution {
//     public String largestOddNumber(String num) {
//         int max_value = Integer.MIN_VALUE;
        
//         char last = num.charAt(num.length() - 1);
//           if ((last - '0') % 2 != 0) {
//             return num;

//         } else{
//             for(int j = 0; j< num.length(); j++){
//               for(int i = j+1; i< num.length(); i++){  
//                 String sub = num.substring(j , i);
//                 //  number = Integer.parseInt(sub);
//                 int number = sub.charAt(sub.length()-1) -  '0';
//                 if( number  %2 !=0){
//                     if(max_value < number){
//                         max_value = number;
//                     } 
//                 }
//             }}
//         }
//         if(max_value > 0) {
//             return String.valueOf(max_value);
//         }
//         return "";
//     }
// }