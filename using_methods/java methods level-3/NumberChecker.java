public class NumberChecker1 {

    static int count(int n) {
        return String.valueOf(n).length();
    }

    static int[] digits(int n) {
        String s = String.valueOf(n);
        int[] d = new int[s.length()];
        for (int i = 0; i < s.length(); i++)
            d[i] = s.charAt(i) - '0';
        return d;
    }

    static boolean armstrong(int n) {
        int[] d = digits(n);
        int sum = 0;
        for (int x : d) sum += Math.pow(x, d.length);
        return sum == n;
    }

    public static void main(String[] args) {
        int n = 153;
        int[] d = digits(n);

        int max = Integer.MIN_VALUE, min = Integer.MAX_VALUE;
        for (int x : d) {
            if (x > max) max = x;
            if (x < min) min = x;
        }

        System.out.println("Digits count: " + count(n));
        System.out.println("Armstrong: " + armstrong(n));
        System.out.println("Largest: " + max);
        System.out.println("Smallest: " + min);
    }
}