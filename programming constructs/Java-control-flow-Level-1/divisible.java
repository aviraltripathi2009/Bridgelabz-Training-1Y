import java.util.Scanner;
class divisible
{
	public static void main("String args[])
	{
		Scanner input=new Scanner(System.in);
		System.out.println("Enter the number");
        int number=input.nextInt();
		int remainder=number%5;
		if(remainder==0)
		{
			System.out.println("Divisible by 5");
		}
		else
		{
			System.out.println("Not divisible by 5");
		}
}
}