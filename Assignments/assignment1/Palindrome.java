package assignment1;
import java.util.*;
class Palindrome{
	public static void main(String args[])
	{
		int a,i;
		Scanner s=new Scanner(System.in);
		System.out.println("Enter any number :");
		a=s.nextInt();
		i=a;
		int rem=0,rev=0;
		while(a>0)
		{
			rem=a%10;
			a=a/10;
			rev=rev*10+rem;
		}
		if(i==rev)
			System.out.println("Given Number is a Palindrome ");
		else
			System.out.println(" Given number is not a Palindrome");
	}
}