import java.util.Scanner;
class bonuses
{
	public static void main(String args[])
	{
		Scanner input=new Scanner(System.in);
		System.out.println("Enter the number:");
		int number=input.nextInt();
		int bonus=(number*5)/100;
        System.out.println("bonus amount:"+bonus);
	}
}