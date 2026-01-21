import java.util.Scaner;
class ProfitLoss
{
	public static void main(String args[])
	{
		Scanner input=new Scanner(System.in);
		System.out.println("Enter cost price:");
		int cost price=input.nextInt();
		System.out.println("Enter selling price:");
		int selling price=input.nextInt();
		int profit=(selling price-cost price);
		int profit percentage=(profit/cost price*100);
		System.out.println("profit:"+profit);
	}
}