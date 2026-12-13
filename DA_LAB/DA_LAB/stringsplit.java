package DA_LAB.DA_LAB;

public class stringsplit {
  public static void main(String[] args){
    String str = "alpha kumar seprated";
    String[] words = str.split(" ");
    for(int i = 0; i < str.length(); i++){
        for(int j=0; j<=i; j++){
            int n = words[i].length();
       System.out.println(words[i].charAt(j));
       System.out.println(words[i].charAt(n-1-j));
       
        }
    }
  }
}
