public class Main {
    public static void main(String[] args) {

        int a = Integer.parseInt("123");
        double b = Double.parseDouble("3.14");
        boolean c = Boolean.parseBoolean("true");
        String d = Integer.toBinaryString(10);
        boolean e = Character.isDigit('5');
        char f = Character.toUpperCase('a');

        System.out.println("Integer: " + a);
        System.out.println("Double: " + b);
        System.out.println("Boolean: " + c);
        System.out.println("Binary: " + d);
        System.out.println("Is Digit: " + e);
        System.out.println("Uppercase: " + f);
    }
}