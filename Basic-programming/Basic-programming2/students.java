import java.util.scanner;
class students
{
	public static void main(String args[])
	{
		Scanner input=new Scanner(System.in);
		System.out.println("Enter the students:");
		int students=input.nextInt();
		int handshakes=(students*(students-1))/2;
		System.out.println("handshakes:"+handshakes);
	}
}