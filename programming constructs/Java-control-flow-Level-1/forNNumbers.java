import java.util.Scanner;
class forNNumbers
{
	public static void main(String args[])
	{
		Scanner input=new Scanner(System.in);
		System.out.println("Enter the number:");
		int n=input.nextInt();
		int sum=0;
		int i=1;
		for(i=1;i<=n;i++);
		{
			int n=n*(n+1)/2;
		}
		System.out.println("sum of numbers:"+sum);
	}
}