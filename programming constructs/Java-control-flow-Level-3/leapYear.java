import java.util.Scanner;
class leapYear
{
	public static void main(String args[])
	{
		Scanner input=new Scanner(System.in);
		System.out.println("Enter the number:");
		int n=input.nextInt();
		if
			(n >= 1582 && (( n%4==0 && n%100 !=0) || ( n%400 == 0)))
			{	
		System.out.println("leap year:");
			}
			else
		{
			System.out.println("not a leap year:");
		}
	}
}