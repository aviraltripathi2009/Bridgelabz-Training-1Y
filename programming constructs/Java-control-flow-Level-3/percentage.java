
import java.util.Scanner;
class percentage
{
	public static void main(String args[])
	{
		Scanner input=new Scanner(System.in);
		System.out.println("Enter physics marks:");
		int physics=input.nextInt();
		System.out.println("Enter chemistry marks:");
		int chemistry=input.nextInt();
		System.out.println("Enter maths marks:");
		int maths=input.nextInt();
		
		int total=physics+chemistry+maths;
		float percentage=(total/300.0f)*100;
		System.out.println("percentage:"+percentage);
		
		if
		(percentage >= 80)
		{
			System.out.println("Grade A");
		}
		else if
		(percentage >= 70)
		{
			System.out.println("Grade B");
		}
		else if
		(percentage >= 60)
		{
			System.out.println("Grade C");
		}
		else if
		(percentage >= 50)
		{
			System.out.println("Grade D");
		}
		else if
		(percentage >= 40)
		{
			System.out.println("Grade E");
		}
		else
		{
			System.out.println("Grade R");
		}
	}
}
		
		
		
		
		
		
		
	
	
		