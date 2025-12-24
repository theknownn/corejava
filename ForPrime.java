import java.util.Scanner;

public class ForPrime{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
	
		int n, cnt=0;
		System.out.println("Enter Value of n");
		n =sc.nextInt();
		for(int i =1; i<=n;i++){
			if(n % i == 0)
				cnt++;
			}
			if(cnt == 2)
				System.out.println("This is Prime ");
			else
				System.out.println("This is not Prime");
	}
}