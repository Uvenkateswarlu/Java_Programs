package assignment1;
import java.util.*;
class Prime1000{
	public static void main(String args[])
	{
		int i,j,k;
		System.out.println("Prime Numbers with in 1000 are :");
		i=1;
		while(100>=i)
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