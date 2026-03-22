import java.util.Scanner;
class table
{
	public static void main(String args[])
	{
		Scanner input=new Scanner(System.in);
		System.out.println("Enter the integer");
		int number=input.nextInt();
		int a[]=new int[4];
		for(int i=0;i<4;i++)
		{
			a[i]=number * (i+6);
			System.out.println(number + "*" + (i+6) + "=" + a[i]);
		}
	}
}