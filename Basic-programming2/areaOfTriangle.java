import java.util.scanner;
class areaOfTriangle
{
	public static void main(String args[])
	{
		System input=new Scanner(System.in);
		System.out.println("Enter the base:");
		int base=input.nextInt;
		System.out.println("Enter the height:");
		int height=input.nextInt;
		double areaOfTriangle=0.5*base*height;
		System.out.println("Area of Triangle:"+areaOfTriangle);
	}
}