import java.util.Scanner;
class perimeter
{
	public static void main(String args[])
	{
		Scanner input=new Scanner(System.in);
		System.out.println("Enter the side:");
		int side=input.nextInt();
		int perimeter=4*side;
		System.out.println("perimeter of square:"+perimeter);
	}
}