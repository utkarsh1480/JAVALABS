package DA_LAB.DA_LAB;
import java.util.*;
public class kRotate {
    public static void main(String[] args) {
      
        Scanner sc = new Scanner(System.in);
        String s1 = sc.nextLine();
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        int sqr = 0;
        for(int i = 0; i< s1.length(); i++) {
                char ch = s1.charAt(i);
                if(Character.isLetter(ch)){
                 sb.append(ch);
                }  
                else{
                 sb2.append(ch);
                }
        }
            
            for(int j = 0; j < sb2.length(); j++) {
              int res = sb2.charAt(j)- '0';
                sqr +=Math.sqrt(res);
            }
            if(sqr % 2 != 0){
               int k = sqr % sb.length(); 
                for(int i = sb.length()-1; i >= sb.length()-k; i--) {
                 
                 sb.insert(0, sb.charAt(sb.length()-1));
                 sb.deleteCharAt(sb.length()-1);   // System.out.println(sb.toString());
            } 
        } else{
            int k = sqr % sb.length(); 
            for(int i = 0; i < k; i++) {
             
             sb.append(sb.charAt(0));
             sb.deleteCharAt(0);
            
        }
        }
        System.out.println(sb.toString()  );
        }
    }

