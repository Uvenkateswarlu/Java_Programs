package assignment1;
import java.util.*;
class Prime{
	public static void main(String args[])
	{
		int a,i,j;
		Scanner s= new Scanner(System.in);
		System.out.println("Enter any Number");
		a=s.nextInt();
		j=0;
		i=1;
		while(a>=i)
		{
			if(a%i==0)
				j++;
			i++;
		}
		if(j==2)
			System.out.println(a+ " is a Prime Number");
		else
			System.out.println(a + " is not a Prime Number");
	}
}