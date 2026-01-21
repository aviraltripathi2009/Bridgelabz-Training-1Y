import java.util.Scanner;
class operation
{
	public static void main(String args[])
	{
		Scanner input=new Scanner(System.in);
		System.out.println("Enter the firstNumber:");
		int firstNumber=input.nextInt();
		System.out.println("Enter the secondNumber:");
		int secondNumber=input.nextInt();
		int addition=firstNumber+secondNumber;
		int substraction=firstNumber-secondNumber;
		int multiplication=firstNumber*secondNumber;
		int division=firstNumber/secondNumber;
		System.out.println("addition:"+addition);
		System.out.println("substraction:"+substraction);
		System.out.println("multiplication:"+multiplication);
		System.out.println("division:"+division);
	}
}

		
		