public class palindrom {
    public static void main(String[] args) {
        int n = 12321;
        int rev = 0;
        int original = n;
        while (n != 0) {
            int digit = n % 10;
            rev = rev * 10 + digit;
            n /= 10;
        }
        if (original == rev) {
            System.out.println(original + "  palindrome.");
        } else {
            System.out.println(original + " not palindrome.");
        }
    }
}
