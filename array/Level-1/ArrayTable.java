import java.util.Scanner;
class ArrayTable
{
	public static void main(String args[])
	{
		Scanner input=new Scanner(System.in);
		System.out.println("Enter the integer:");
		int number=input.nextInt();
		int a[]=new int[10];
		for(int i=0;i<10;i++)
		{
			a[i]=number*(i+1);
			 System.out.println(number+"*"+(i+1)+"="+a[i]);
		}
		 }
		}
			
		