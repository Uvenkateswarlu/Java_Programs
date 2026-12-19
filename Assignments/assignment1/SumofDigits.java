package assignment1;
import java.util.*;
class SumofDigits{
	public static void main(String args[])
	{
		int a;
		Scanner s=new Scanner(System.in);
		System.out.println("Enter any number :");
		a=s.nextInt();
		int sum=0;
		while(a>0)
		{
			sum=sum+a%10;
			a=a/10;
		}
		System.out.println("Sum of the digits of the given number is :  "+sum);
	}
}