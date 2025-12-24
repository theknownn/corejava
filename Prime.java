import java.util.Scanner;

public class Prime{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);

		long n; 
		long cnt =0;
		System.out.println("Enter value of n");
		n =sc.nextLong();

		for(int i =2; i<=Math.sqrt(n);i++){
			if(n % i == 0)
				cnt++;
		}
			if(cnt == 0)
				System.out.println("This is Prime ");
			else
				System.out.println("This is not Prime");
	}
}