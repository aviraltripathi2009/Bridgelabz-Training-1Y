import java.util.Scanner;

public class StringLengthDemo {

    public static int findLength(String str) {
        int count = 0;
        try {
            while (true) {
                str.charAt(count);
                count++;
            }
        } catch (Exception e) {
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter string: ");
        String str = sc.next();

        int len1 = findLength(str);
        int len2 = str.length();

        System.out.println("Without length(): " + len1);
        System.out.println("Using length(): " + len2);

        sc.close();
    }
}