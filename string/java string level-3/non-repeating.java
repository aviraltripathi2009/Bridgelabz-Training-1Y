import java.util.Scanner;

public class FirstNonRepeating {

    public static char findChar(String str) {
        int[] freq = new int[256];

        for (int i = 0; i < str.length(); i++) {
            freq[str.charAt(i)]++;
        }

        for (int i = 0; i < str.length(); i++) {
            if (freq[str.charAt(i)] == 1) {
                return str.charAt(i);
            }
        }

        return ' ';
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter string: ");
        String str = sc.next();

        char ch = findChar(str);

        if (ch != ' ')
            System.out.println("First non-repeating character: " + ch);
        else
            System.out.println("No non-repeating character");

        sc.close();
    }