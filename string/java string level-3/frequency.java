import java.util.Scanner;

public class CharFrequency {

    public static String[][] findFrequency(String str) {
        int[] freq = new int[256];

        for (int i = 0; i < str.length(); i++) {
            freq[str.charAt(i)]++;
        }

        int count = 0;
        for (int i = 0; i < 256; i++) {
            if (freq[i] > 0) count++;
        }

        String[][] result = new String[count][2];
        int k = 0;

        for (int i = 0; i < 256; i++) {
            if (freq[i] > 0) {
                result[k][0] = String.valueOf((char) i);
                result[k][1] = String.valueOf(freq[i]);
                k++;
            }
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter string: ");
        String str = sc.next();

        String[][] res = findFrequency(str);

        System.out.println("Char\tFreq");
        for (int i = 0; i < res.length; i++) {
            System.out.println(res[i][0] + "\t" + res[i][1]);
        }

        sc.close();
    }
}