import java.util.Scanner;
class smallest
{
	public static void main(String args[])
	{
		Scanner input=new Scanner(System.in);
		System.out.println("Enter number1:");
		int number1=input.nextInt();
		System.out.println("Enter number2:");
		int number2=input.nextInt();
		System.out.println("Enter number3:");
		int number3=input.nextInt();
		if(number1 < number2 && number1 < number3)
		{
			System.out.println("smallest number is:"+number1);
		}
		else if(number2 < number1 && number2 < number3)
		{
			System.out.println("smallest number is:"+number2);
		}
		else
		{
			System.out.println("smallest number is:"+number3);
		}
	}
}
			