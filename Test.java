import java.util.Scanner;

public class Test{
	public static void main(String[] args){
		int a, b;
		String ch;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter values of a b and ch :");
		a = sc.nextInt();
		b=sc.nextInt();
		ch=sc.next();

		System.out.println("Numbers are "+a+"and "+b+" as well as char is "+ch);
	}	
}