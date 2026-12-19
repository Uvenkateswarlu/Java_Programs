package assignment1;
import java.util.*;
public class Factors{
	public static void main(String args[])
	{
	int a, i=1;
	Scanner s=new Scanner(System.in);
	System.out.println("Enter Any Number : ");
	a=s.nextInt();
	System.out.println("Factors of the given number are : " );
	while(a>=i)
	{
		if (a%i==0)
			System.out.print(i +"\t");
		i++;
	}
	}
}