import java.util.Scanner;
class discount
	{
		public static void main(String args[])
		{
Scanner input=new Scanner(System.in);
System.out.println("Enter fee:");
int fee=input.nextInt();
System.out.println("Enter discount:");
int discount=input.nextInt();
double discountedAmount=fee*discount;
double discountedPrice=fee-discountedAmount;
System.out.println("discountedAmount:"+discountedAmount);
System.out.println("discountedPrice:"+discountedPrice);
		}
	}		