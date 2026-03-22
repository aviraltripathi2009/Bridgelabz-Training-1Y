import java.util.Scanner;

public class UniqueChars {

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

    public static char[] uniqueChars(String str) {
        int len = findLength(str);
        char[] temp = new char[len];
        int k = 0;

        for (int i = 0; i < len; i++) {
            char ch = str.charAt(i);
            boolean isUnique = true;

            for (int j = 0; j < i; j++) {
                if (ch == str.charAt(j)) {
                    isUnique = false;
                    break;
                }
            }

            if (isUnique) {
                temp[k++] = ch;
            }
        }

        char[] result = new char[k];
        for (int i = 0; i < k; i++) {
            result[i] = temp[i];
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter string: ");
        String str = sc.next();

        char[] result = uniqueChars(str);

        System.out.print("Unique characters: ");
        for (char c : result) {
            System.out.print(c + " ");
        }

        sc.close();
    }
}