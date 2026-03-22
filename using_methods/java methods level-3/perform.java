public class NumberChecker3 {

    static int reverse(int n) {
        int rev = 0;
        while (n > 0) {
            rev = rev * 10 + n % 10;
            n /= 10;
        }
        return rev;
    }

    public static void main(String[] args) {
        int n = 121;

        System.out.println("Reverse: " + reverse(n));
        System.out.println("Palindrome: " + (n == reverse(n)));
    }
}