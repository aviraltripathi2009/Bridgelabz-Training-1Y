import java.util.Scanner;
class profitLoss
{
	public static void main(String args[])
	{
		Scanner input=new Scanner(System.in);
		System.out.println("Enter costPrice:");
		int costPrice=input.nextInt();
		System.out.println("Enter sellingPrice:");
		int sellingPrice=input.nextInt();
		double profit=sellingPrice-costPrice;
		double profitPercentage=(profit/costPrice)*100;
		System.out.println("profit:"+profit);
		System.out.println("profitPercentage:"+profitPercentage);
	}
}