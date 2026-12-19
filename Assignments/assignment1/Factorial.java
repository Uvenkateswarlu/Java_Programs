package assignment1;
import java.util.*;
public class Factorial{
public static void main(String args[])
{
	int a,fact=1, i=1;
	Scanner s=new Scanner(System.in);
	System.out.println("Enter any number :");
	a=s.nextInt();
	while(a>=i)
	{
		fact=fact*i;
		i++;
	}
	System.out.println("Factorial of the given number is : " + fact);
}

}