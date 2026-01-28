import java.util.Scanner;
class rocket
{
	public static void main(String args[])
	{
		Scanner input=new Scanner(System.in);
		System.out.println("Enter the number:");
		int n=input.nextInt();
		int i=n;
        while(i >= 1)
		{
			System.out.println(i);
			i--;
		}
		System.out.println("rocket launch!");
	}
}