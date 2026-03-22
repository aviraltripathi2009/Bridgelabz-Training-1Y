import java.util.Scanner;
class age
{
	public static void main(String args[])
	{
		Scanner input=new Scanner(System.in);
		System.out.println("Enter the number:");
		int n=input.nextInt();
		int age[]=new int[10];
		for(int i=0;i<10;i++)
		{
	     age[i]=input.nextInt();
	 
		 if(age[i] >= 18)
		 {
			 System.out.println("can vote");
		 }
		 else
		 {
			 System.out.println("cannot vote");
		 }
	}
}
}
		 
		
	