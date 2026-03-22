import java.util.Scanner;
class numbers
{
	public static void main(String args[])
	{
		Scanner input=new Scanner(System.in);
		int a[]=new int[5];
		System.out.println("Enter 5 numbers:");
		for(int i=0;i<5;i++)
		{
			a[i]=input.nextInt();
	     if(a[i]>0)
		 {
			 System.out.println("positive");
			 
			 if(a[i] % 2 == 0)
				 System.out.println("even");
			 
			 else
				 System.out.println("odd");
			}
		 else if (a[i] < 0)
		 {
			 System.out.println("negative");
		 }
		 else
		 {
			 System.out.println("zero");
		 }
		}
		if(a[0] == a[4])
			System.out.println("first and last are equal");
		else if(a[0]>a[4])
			System.out.println("first is greater");
		else
			System.out.println("last is greater");
	}
}
		 