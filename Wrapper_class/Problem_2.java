public class Main {
    public static void main(String[] args) {

        Double obj = 45.67;   // Wrapper object

        double d = obj;       // to primitive double
        int i = (int) d;      // to primitive int (casting)

        System.out.println("Double value: " + d);
        System.out.println("Integer value: " + i);
    }
}