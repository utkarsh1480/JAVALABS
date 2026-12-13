package DA_LAB.DA_LAB;
import java.util.*;
public class Rev {
    public static void main(String[] args) {
       
        String s = "i am a student";
        StringBuilder sb = new StringBuilder();
        String sa = s.trim();
        String str[] = sa.split(" ");
        for(String st : str) {
            System.out.println(st);
        }
        // int i = sa.length()-1;
        // int j = sa.length();
        // 
        // while(i >= 0){
        //     if(i==0){ 
        //         String sub = sa.substring( 0 , j);
        //     sb.append(sub);
        //     }

        //     if (sa.charAt(i) == ' ') {
        //         if(i+1 <j){
        //     String sub = sa.substring( i+1 , j );
        //     sb.append(sub);
        //     sb.append(" ");
        //         }
        //     j =i;

        //     } 
        //         i--;
        // }
        
        // return sb.toString();
        for(int i = str.length-1; i>=0; i--){
            sb.append(str[i]);
            if(i!=0){
                sb.append(" ");
            }
        }
        System.out.println(sb.toString());
    }
}
