import java.util.Scanner;
class Harry
{
	public static void main (String agrs[])
	{
		Scanner input=new Scanner(System.in);
		System.out.println("Enter the birthYear:");
		int birthYear=input.nextInt();
		System.out.println("Enter the currentYear:");
		int currentYear=input.nextInt();
int age=currentYear-birthYear;
System.out.println("Harry age is:"+age);
	}
}