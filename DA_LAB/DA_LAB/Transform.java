package DA_LAB.DA_LAB;

public class Transform {
    public static void main(String[] args) {
        String str = "abc123AD#4@##123";
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < str.length(); i++){
           char ch = str.charAt(i);
           if(Character.isLetter(ch)){
            sb.append(Character.toLowerCase(ch));
           } else{
            sb.append(ch);
           } 
        //    sb.append(ch);
        }
            
        System.out.println(sb.toString());
        }
           
    }
