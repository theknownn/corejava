import java.util.Scanner;
	
public class Reverse{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		int n;
		System.out.println("Enter value of n ");
		n = sc.nextInt();
		
		System.out.println("Reverse Number is :"+StringBuffer(n+" ").reverse().toString());
	}

}