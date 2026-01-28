import java.util.Scanner;
class Armstrong
{
	public static void main(String args[])
	{
		Scanner input=new Scanner(System.in);
		System.out.println("Enter the number:");
		int n=input.nextInt();
		int sum=0;
		int originalNumber=n;
		while(originalNumber !=0)
		{
		 int digit=originalNumber % 10;
		 sum=sum+(digit*digit*digit);
		 originalNumber=originalNumber/10;
		}
		if
		(sum == n)
		{
			System.out.println("Armstrong number");
		}
		else
		{
			System.out.println("not an Armstrong number");
		}
	}
}