public class overloading {

    public static float sum(float a, float b) {
        return a+b;
    }
    public static int sum(int a , int b, int c) {
        return a+b+c;
    }
    public static void main(String[] args) {
        float a =5;
        float b = 4;
        int c = 10;
        System.out.println(sum(a,b));
    }
}
