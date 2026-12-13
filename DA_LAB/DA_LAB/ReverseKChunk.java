package DA_LAB.DA_LAB;

public class ReverseKChunk {
    public static void main(String[] args) {
        String str = "HelloWorldJavaHoware";
        int k = 2; // Size of each chunk
        StringBuilder sb = new StringBuilder(str);

       for(int i =k; i< sb.length(); i += 2k){
        sb.substring(i, i+k).reverse();
       }
    }

}
