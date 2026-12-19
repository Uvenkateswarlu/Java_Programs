package assignment1;
import java.util.*;
class Perfect1000{
	public static void main(String args[]){
		int i=1,j=1, sum=0;
		System.out.println("Perfect numbers with in 1000 numbers are:");
		while(1000>=i)
		{
			sum=0;
			j=1;
			while(i>j)
			{
				if(i%j==0){
					sum=sum+j;
				}
				j++;
			}
			if(i==sum)
			{
				System.out.println(i);
			}
			i++;
			
		}
	}
}