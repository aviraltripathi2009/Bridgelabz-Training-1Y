import java.util.Scanner;

public class SplitSimple {

    public static String[] mySplit(String str) {
        int spaces = 0;

        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == ' ') {
                spaces++;
            }
        }

        String[] words = new String[spaces + 1];
        int start = 0, k = 0;

        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == ' ') {
                words[k++] = str.substring(start, i);
                start = i + 1;
            }
        }

        words[k] = str.substring(start);
        return words;
    }

    public static boolean compare(String[] a, String[] b) {
        if (a.length != b.length) return false;

        for (int i = 0; i < a.length; i++) {
            if (!a[i].equals(b[i])) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter text: ");
        String text = sc.nextLine();

        String[] a = mySplit(text);
        String[] b = text.split(" ");

        System.out.println("My split:");
        for (String w : a) System.out.print(w + " ");

        System.out.println("\nBuilt-in split:");
        for (String w : b) System.out.print(w + " ");

        System.out.println("\nSame: " + compare(a, b));

        sc.close();
    }
}