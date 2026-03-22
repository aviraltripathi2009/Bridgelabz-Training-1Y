public class NumberChecker2 {

    static int[] digits(int n) {
        String s = String.valueOf(n);
        int[] d = new int[s.length()];
        for (int i = 0; i < s.length(); i++)
            d[i] = s.charAt(i) - '0';
        return d;
    }

    public static void main(String[] args) {
        int n = 21;
        int[] d = digits(n);

        int sum = 0, sumSq = 0;
        int[] freq = new int[10];

        for (int x : d) {
            sum += x;
            sumSq += Math.pow(x, 2);
            freq[x]++;
        }

        System.out.println("Sum: " + sum);
        System.out.println("SumSq: " + sumSq);
        System.out.println("Harshad: " + (n % sum == 0));

        for (int i = 0; i < 10; i++)
            if (freq[i] > 0)
                System.out.println(i + " -> " + freq[i]);
    }
}