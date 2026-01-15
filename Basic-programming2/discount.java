import java.util.Scanner;
class discount
	{
		public static void main(String args[])
		{
Scanner input=new Scanner(System.in);
System.out.println("Enter fee:");
int f=input.nextInt();
System.out.println("Enter discount:");
int d=input.nextInt();
double discount=f*d;
System.out.println("discounted amount:"+discount);
		}
	}		