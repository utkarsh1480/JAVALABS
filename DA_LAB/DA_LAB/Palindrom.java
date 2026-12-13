package DA_LAB.DA_LAB;

public class Palindrom {
    public static void main(String[] args) {
        String str = "quickquick";
        StringBuilder sb = new StringBuilder(str);
        sb.reverse();
        if(str.equals(sb.toString())) {
            System.out.println( " is a palindrome");
        } else {
            System.out.println( "is not a palindrome");
        }
    }
}
