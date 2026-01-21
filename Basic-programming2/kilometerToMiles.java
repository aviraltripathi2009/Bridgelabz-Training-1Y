import java.util.Scanner;
class kilometerToMiles
{
	public static void main(String args[])
	{
		Scanner input=new Scanner(System.in);
		System.out.println("Enter distance in kilometers:");
		double kilometer=input.nextDouble();
		double miles=kilometer*1.6;
		System.out.println("distance in miles:"+miles);
	}
}