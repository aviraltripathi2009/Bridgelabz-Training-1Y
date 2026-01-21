import java.util.Scanner;
class d
{
	public static void main(String args[])
	{
		Scanner input=new Scanner(System.in);
		System.out.println("Enter miles:");
		double m=input.nextDouble();
		double d=m*1.6;
		System.out.println("d in kilometers:"+d);
	}
}