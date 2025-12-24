import java.util.Scanner;

public class WhilePrime{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);

		long n;
		long cnt =0;
		System.out.println("Enter value of n ");
		n = sc.nextLong();
		
		int i =1 ;
		while(i<=n){
				if(n % i ==0)
					cnt++;
			i++;	
		}	
		if(cnt ==2)
				System.out.println("This is Prime number");
		else
			System.out.println("This is not Prime number");
	}	
}