package assignment1;
import java.util.*;
class NumberDigit{
	public static void main(String args[])
	{
		int a, i;
		int rem;
		Scanner s=new Scanner(System.in);
		System.out.println("Enter any Number");
		a=s.nextInt();
		i=a;
		while(i>0)
		{
			rem=0;
			rem=i%10 + rem;
			System.out.println(rem);
			i=i/10;
		}
	}
}