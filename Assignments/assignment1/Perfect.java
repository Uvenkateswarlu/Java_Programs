package assignment1;
import java.util.*;
class Perfect
{
	public static void main (String args[])
	{
		int a,i=1,sum=0,perfect;
		Scanner s=new Scanner(System.in);
		System.out.println("Enter any Number :");
		a=s.nextInt();
		while(a>i)
		{
			if(a%i==0)
			{
				sum=sum+i;
			}
			i++;
		}
		if (sum==a)
			System.out.println("Given number is a Perfect Number");
		else
			System.out.println("Given number is not a Perfect Number");
	}
}