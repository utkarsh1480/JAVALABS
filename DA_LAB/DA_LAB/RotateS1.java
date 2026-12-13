package DA_LAB.DA_LAB;

public class RotateS1 {
    public static void main(String[] args) {
        String s1 = "ABCDE";
        String s2 = "ABCD";
        int k =2;
        StringBuilder sb = new StringBuilder(s1);
        int n1 = sb.length();
        StringBuilder sb2 = new StringBuilder(s2);
        StringBuilder sb3 = new StringBuilder("");
        for(int i = sb.length()-1; i >= sb.length()-k; i--) {
               
               sb.insert(0, sb.charAt(n1-1));
               sb.deleteCharAt(n1);
               
                // System.out.println(sb.toString());
        }
        for(int i = 0; i < k; i++) {
               
            sb2.append(sb2.charAt(0));
            sb2.deleteCharAt(0);
            
            //  System.out.println(sb2.toString());
     }
     sb3.append(sb);
     sb3.append(sb2);
       if(sb3.toString().equals(sb3.reverse().toString())) {
           System.out.println("is a palindrome");
       } else {
           System.out.println("is not a palindrome");
       }
    }
}
