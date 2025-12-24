import java.util.Scanner;

public class TestWhile{
	public static void main(String[] args){
	Scanner sc = new Scanner(System.in);
		int n,sum=0;
	System.out.println("Enter Value of n ");
	n = sc.nextInt();
	
	int i =1;
	while(i<=n){
		sum +=i;
		i++;
	}
		System.out.println("Sum is "+sum);
	}	
}