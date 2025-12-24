import java.util.*;
import java.lang.*;

public class Combine{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		int a, b;

		System.out.println("Enter Values of A & B");			
		a = sc.nextInt();
		b = sc.nextInt();
			
		System.out.println("Arithmetic Operation of A & B are as Follows :");
		System.out.println("Addition is :"+(a+b));
		System.out.println("Subtraction Is :"+(a-b));
		System.out.println("Multiplication Is :"+(a*b));
		System.out.println("Division Is :"+(a/b));
	}
}
		