public class UnitConvertor {

    static double yardsToFeet(double yards) {
        return yards * 3;
    }

    static double feetToYards(double feet) {
        return feet * 0.333333;
    }

    static double metersToInches(double m) {
        return m * 39.3701;
    }

    static double inchesToMeters(double in) {
        return in * 0.0254;
    }

    static double inchesToCm(double in) {
        return in * 2.54;
    }

    public static void main(String[] args) {
        System.out.println("Yards to Feet: " + yardsToFeet(5));
        System.out.println("Feet to Yards: " + feetToYards(15));
        System.out.println("Meters to Inches: " + metersToInches(2));
        System.out.println("Inches to Meters: " + inchesToMeters(10));
        System.out.println("Inches to Cm: " + inchesToCm(10));
    }
}