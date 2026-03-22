import java.util.Scanner;
class OddEven
{
	public static void main(String args[])
	{
		Scanner input=new Scanner(System.in);
		System.out.println("Enter the number");
		int n=input.nextInt();
		int odd[]=new int[(n+1)/2];
		int even[]=new int[n/2];
		for(int i=1;i<=n;i++)
		{
		if(i%2 == 0)
		even[i/2-1]=i;
	    else
			odd[i/2]=i;
		}
		System.out.println("odd:");
		for(int x:odd)
			System.out.println(x + " ");
		
		System.out.println("\nEven:");
		for(int x:even)
			System.out.println(x + " ");
	}
}
		