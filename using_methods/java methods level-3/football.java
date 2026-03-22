public class TeamHeights {

    static int sum(int[] a) {
        int s = 0;
        for (int x : a) s += x;
        return s;
    }

    static int min(int[] a) {
        int m = a[0];
        for (int x : a) if (x < m) m = x;
        return m;
    }

    static int max(int[] a) {
        int m = a[0];
        for (int x : a) if (x > m) m = x;
        return m;
    }

    public static void main(String[] args) {
        int[] h = new int[11];

        for (int i = 0; i < 11; i++) {
            h[i] = 150 + (int)(Math.random() * 101);
            System.out.print(h[i] + " ");
        }

        System.out.println("\nMean: " + (sum(h) / h.length));
        System.out.println("Shortest: " + min(h));
        System.out.println("Tallest: " + max(h));
    }
}