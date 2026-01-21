import java.util.Scanner;
class volumeofearth
{
	public static void main(String args[])
	{
		Scanner input=new Scanner(System.in);
		System.out.println("Enter radius:");
		double radius=input.nextInt();
		double volume=(4/3)*3.14*radius*radius*radius;
		System.out.println("volume:"+volume);
	}
}
