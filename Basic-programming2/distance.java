import java.util.Scanner;
class distance
{
	public static void main(String args[])
	{
		Scanner input=new Scanner(System.in);
		System.out.println("Enter the distance:");
		int distance=input.nextInt();
		int yards=1760*distance;
		int miles=3*distance;
		System.out.println("yards:"+yards);
		System.out.println("miles:"+miles);
	}
}
