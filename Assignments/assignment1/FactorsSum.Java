package assignment1;
import java.util.*;
public class FactorsSum
{
	public static void main (String args[])
	{
		int a,i=1, sum=0;
		Scanner s=new Scanner(System.in);
		System.out.println("Enter any Number : ");
		a=s.nextInt();
		System.out.println("Factors of the given number are : ");
		while (a>=i)
		{
			if(a%i==0){
				System.out.print(i+"\t");
				sum=sum+i;
			}
			i++;
		}
		System.out.println("Sum of the Factors of the given number are "+ sum);
	}
}