public class stringBuilder {

    public static void toUpperCase(String str ) {
        StringBuilder sb = new StringBuilder("");
        char ch = Character.toUpperCase(str.charAt(0));
        sb.append(ch);
for (int i = 1; i < str.length(); i++) {
    if(str.charAt(i) == ' ' && i<  str.length()-1 ) {
        sb.append(str.charAt(i));
        char vh = Character.toUpperCase(str.charAt(i+1));
        sb.append(vh);
        i++;

    } else{
        sb.append(str.charAt(i));
    }
}
   System.out.println(sb);
    }
            // /   amazon
   public static void Minimum(String str ){
    StringBuilder sb = new StringBuilder("");
    int index =0;
    int count = 1;
    for(int i =1; i<str.length(); i++) {
        if(str.charAt(index)== str.charAt(i)) {
            count++;
            index++;
            } else {
                sb.append(str.charAt(i));
                sb.append(count);
                count = 1;

        }
        sb.append(str.charAt(i));
        sb.append(count);
    }
    System.out.println(sb);
   }

    public static void main(String[] args) {
        // StringBuilder sb = new StringBuilder("");
        // for(char ch= 'a'; ch<'z'; ch++) {
        //     sb.append(ch);
            
        // }
        // System.out.println(Character.toUpperCase(sb));
        // System.out.println(sb);
        // String str = "i am utkarsh";
        // toUpperCase(str);
        String str = "aaaabbbccc";
         Minimum(str);

    }
}
