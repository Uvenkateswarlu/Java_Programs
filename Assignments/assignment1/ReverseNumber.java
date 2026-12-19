package assignment1;
import java.util.*;
class ReverseNumber{
	public static void main(String args[])
	{
		int a;
		Scanner s=new Scanner(System.in);
		System.out.println("Enter any number :");
		a=s.nextInt();
		int rem=0,rev=0;
		while(a>0)
		{
			rem=a%10;
			a=a/10;
			rev=rev*10+rem;
		}
		System.out.println("Reverse of the given number is  :  "+rev);
	}
}