import java.util.Scanner;
class tallest
{
	public static void main(String args[])
	{
		Scanner input=new Scanner(System.in);
		System.out.println("Enter the number");
		int n=input.nextInt();
		int age[]=new int[3];
		int height[]=new int[3];
		for(int i=0;i<3;i++)
		{
			age[i]=input.nextInt();
			height[i]=input.nextInt();
		}
		int young=age[0];
		int tall=height[0];
		for(int i=1;i<3;i++)
		{
			if(age[i]<young)
				young=age[i];
			
			if(height[i]>tall)
				tall=height[i];
		}
		System.out.println("youngest="+young);
		System.out.println("tallest="+tall);
	}
}
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		