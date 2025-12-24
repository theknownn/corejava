import java.util.Scanner;

public class PatternThree{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		int n;
		System.out.println("Enter Value of n :");
		n =sc.nextInt();
		int cnt=1;
		for(int i =1; i<=n;i++){
			int c = cnt;
			for(int j =1; j<=n-2;j++){
				if( i % 2 != 0){
					System.out.print(cnt++);
				}else{
					System.out.print(cnt--);
				}
			}
			System.out.println();
			cnt = c+3;
		}
	}
		
}