import java.util.Scanner;

public class TestPerfect{
	public static void main(String[] args){
	Scanner  sc = new Scanner(System.in);
	int n, sum =0;
	System.out.println("Enter Value of n :");
	n = sc.nextInt();
	for(int i =1;i<=n/2;i++){
		if(n % i ==0)
			sum +=i ;	
	}
		if(sum == n)
				System.out.println("This is Perfect Number ");
		else
			System.out.println("This is not Perfect Number");
	}	
}