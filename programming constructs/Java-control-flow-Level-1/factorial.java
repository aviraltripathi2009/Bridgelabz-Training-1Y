import java.util.Scanner;
class factorial
{
	public static void main(String args[])
	{
		Scanner input=new Scanner(System.in);
        System.out.println("Enter the number:");
		int n=input.nextInt();
		int i=1;
		int factorial=1;
		while(i <= n)
		{
         factorial=factorial*i;
		 i++;
		}
		System.out.println("factorial:"+factorial);
	}
}
		