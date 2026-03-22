import java.util.Scanner;

public class BMI {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double[][] data = new double[10][2];
        String[][] result = new String[10][4];

        for (int i = 0; i < 10; i++) {
            System.out.print("Weight: ");
            data[i][0] = sc.nextDouble();

            System.out.print("Height(cm): ");
            data[i][1] = sc.nextDouble();

            double h = data[i][1] / 100.0;
            double bmi = data[i][0] / (h * h);

            String status;
            if (bmi < 18.5) status = "Underweight";
            else if (bmi < 25) status = "Normal";
            else if (bmi < 30) status = "Overweight";
            else status = "Obese";

            result[i][0] = String.valueOf(data[i][0]);
            result[i][1] = String.valueOf(data[i][1]);
            result[i][2] = String.valueOf(bmi);
            result[i][3] = status;
        }

        System.out.println("Weight\tHeight\tBMI\tStatus");

        for (int i = 0; i < 10; i++) {
            System.out.println(result[i][0] + "\t" + result[i][1] + "\t" + result[i][2] + "\t" + result[i][3]);
        }

        sc.close();
    }
}