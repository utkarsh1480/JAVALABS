public class tilesProblrm {

    public static int tileProblem(int n) {
        if(n == 0 || n == 1) {
            return 1;
        }
        int tnm1 = tileProblem(n-1);
        int tnm2 = tileProblem(n-2);
        return tnm1+tnm2;
    }
    public static void main(String[] args) {
        System.out.println(tileProblem(4));
    }
}
