import java.util.*;



public class string {
    public static void printChar(String name) {
        for(int i = 0; i<name.length(); i++) {
            System.out.println(name.charAt(i));
        }
    }

    public static boolean palendrom(String str) {
        boolean value = true;
        int beg = 0;
        int end = str.length()-1;
        while(beg < end) {
            if(str.charAt(beg) == str.charAt(end)) {
                beg++;
                end--;
            } else {
                return false;
            }
            
        }
        return value;
    }

        //    shortest path
     public static void sortestPath(String path) {
        int x = 0;
        int y = 0;
        for(int i = 0; i<path.length(); i++) {
            char dir = path.charAt(i);
            if(path.charAt(i) == 'N') {
                y++;
            } else if(dir == 'S') {
                y--;
            } else if(dir== 'E') { 
                x++;
            } else {
                x--;
            }
           
            }
            System.out.println(Math.sqrt((y*y)+(x*x)));
        }
         
     
    public static void main(String[] args) {
        // String str = "Hello, World!";
        // System.out.println(str);
    //    Scanner sc = new Scanner(System.in);
    //    String firstName = "utkarsh";
    //    String lastName = "kushwaha";
    //    String name = firstName + " " + lastName;
    //    String str = "racecar";
    //    System.out.println(palendrom(str));
    // //    printChar(name);

    // String path = "WNEENESENNN";
    // sortestPath(path);

    String str1 = "apple";
    String str2 = "mango";
    String str3 = "banana";
    if(str1.compareToIgnoreCase(str2))
    }
}
