package assignment1;
import java.util.*;
class PrimeRange{
	public static void main(String args[])
	{
		int i,j,k,a;
		Scanner s=new Scanner(System.in);
		System.out.println("Enter any Range :");
		a=s.nextInt();
		System.out.println("Prime Numbers with in 1000 are :");
		i=1;
		while(a>=i)
		{
			j=1;
			k=0;
			while(i>=j){
			if(i%j==0)
				k++;
			j++;
			}
		if(k==2)
			System.out.println(i);
		i++;
	}
	}
}