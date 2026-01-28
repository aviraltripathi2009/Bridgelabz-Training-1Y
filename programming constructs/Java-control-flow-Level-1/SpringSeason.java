import java.util.Scanner;
class SpringSeason
{
	public static void main(String args[])
	{
		Scanner input=new Scanner(System.in);
		System.out.println("Enter the month(1-12):");
		int month=input.nextInt();
		System.out.println("Enter date:");
		int date=input.nextInt();
		if(month == 3 && date >= 21) || (month == 4) || (month == 5) || (month == 6 && date <= 20))
			{
			System.out.println("its a SpringSeason:");
		}
		else
		{
			System.out.println("not a SpringSeason:");
		}
	}
}