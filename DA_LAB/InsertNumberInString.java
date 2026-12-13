package DA_LAB;
import java.util.*;
public class InsertNumberInString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StringBuilder sb = new StringBuilder("");
        String str = sc.nextLine();
        int N = sc.nextInt();
       for(int i = 0; i< str.length(); i++){
        if(i%2 != 0){
            sb.append(N);
            sb.append(str.charAt(i));
        }
        else{
           21
            sb.append(str.charAt(i));
        }

       }
  System.out.println(sb.toString());
        
    }
}
