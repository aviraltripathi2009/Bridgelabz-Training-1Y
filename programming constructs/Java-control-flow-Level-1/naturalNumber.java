import java.util.Scanner;
class naturalNumber
{
	public static void main(String args[])
	{
		Scanner input=new Scanner(System.in);
		System.out.println("Enter the number:");
		int n=input.nextInt();
		int i=1,sum=0;
		while(i <= n){
			sum=sum + i;
			i++;
		}
			int formula=n*(n+1)/2;
		System.out.println("sum="+sum);
		System.out.println("formula="+formula);
	}
}
