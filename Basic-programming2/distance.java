import java.util.Scanner;
class Distance
{
	public static void main(String args[])
	{
		Scanner input=new Scanner(System.in);
		System.out.println("Enter miles:");
		double m=input.nextDouble();
		double distance=m*1.6;
		System.out.println("distance in kilometers:"+distance);
	}
}