import java.util.Scanner;
class tallest
{
	public static void main(String args[])
	{
		Scanner input=new Scanner(System.in);
		System.out.println("Enter the number");
		int n=input.nextInt();
		int a[]=new int[10];
		int i=0;
		while(n!=0)
		{
			a[i]=n%10;
			n=n/10;
			i++;
		}
		int largest[0];
		int second[10];
		for(int j=0;j<1;j++){
	     if(a[j]>largest){
			 second=largest;
			 largest=a[i];
		 }
		 else  if(a[j]>second 
		