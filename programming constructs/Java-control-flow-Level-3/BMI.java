import java.util.Scanner;
class BMI
{
public static void main(String args[])
{
	Scanner input=new Scanner(System.in);
	System.out.println("Enter the number:");
	int n=input.nextInt();
	int weight=n;
	int height=n;
	int BMI=weight/(height*height);
	if
	(BMI <= 18.4)
	{
		System.out.println("underweight:");
	}
	else if
	(BMI >= 18.5 && BMI <=24.9)
	{
	System.out.println("normal:");
	}
	else if
	(BMI >= 25.0 && BMI <=39.9)
	{
		System.out.println("overweight:");
	}
	else
	{
		System.out.println("obese:");
	}
}

}
	
	