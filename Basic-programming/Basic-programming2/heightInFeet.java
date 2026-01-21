import java.util.Scanner;
class heightInFeet
{
	public static void main(String args[])
	{
		Scanner input=new Scanner(System.in);
		System.out.println("Enter the height:");
		int height=input.nextInt();
		int feet=height/12;
		int inches=height%12;
		System.out.println("feet:"+feet);
		System.out.println("inches:"+inches);
	}
}