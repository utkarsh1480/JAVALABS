package DA_LAB.DA_LAB;

public class SplitExample {
    public static void main(String[] args) {
        String str = "Hello World Java Howare";
        String arr[] = str.split(" ");
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < (arr.length / 2); i++) {
            String left = arr[i];
            String right = arr[arr.length - 1 - i];
            for (int j = 0; j <= i; j++) {
                sb.append(left.substring(0, i+1));
                sb.append(right.substring(right.length()-1-i, right.length()));
               
            }
        }
        System.out.println(sb.toString());
       
    }
}
