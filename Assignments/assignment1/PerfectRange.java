package assignment1;
import java.util.*;

class PerfectRange{
	public static void main(String args[])
	{
		int a,i=1,j=1,sum=0;
		Scanner s=new Scanner(System.in);
		System.out.println("Enter the Range :");
		a=s.nextInt();
		System.out.println("Perfect Numbers with in the given range are : ");
		while(a>=i)
		{
			sum=0;
			j=1;
			while(i>j){
				if(i%j==0)
				{
					sum=sum+j;
				}
				j++;
			}
			if(i==sum){
				System.out.println(i);
			}
			i++;
		}
	}
}