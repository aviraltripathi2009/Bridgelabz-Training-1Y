import java.util.Scanner;
class averageMark
{
	public static void main(String args[])
	{
		Scanner input=new Scanner(System.in);
		System.out.println("Enter the maths:");
		int m=input.nextInt();
		System.out.println("Enter the physics:");
		int p=input.nextInt();
		System.out.println("Enter the chemistry:");
		int c=input.nextInt();
		int averageMark=(m+p+c)*100/300;
		System.out.println("sams averageMark is:"+averageMark);
	}
}