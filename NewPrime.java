import java.util.Scanner;

public class NewPrime{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);

		int n;
		boolean flag =true;
		
		System.out.println("Enter Value of n :");
		n = sc.nextInt();
	
		if(n == 1){
				System.out.println("Not a Prime Number ");	
				System.exit(0);
		}
		if(n==2 || n ==3){
				System.out.println("Prime Number ");
				System.exit(0);
		}
		if(n %2 ==0 || n% 3 == 0){
				System.out.println("Not a Prime Number");
				System.exit(0);
		}else{
			for(int i =5; i<=Math.sqrt(n);i++){
				if(n % i == 0 || n %(i+2) ==0 ){
					flag = false;
					break;
				}
			}	
			if(flag){
				System.out.println("Prime Number");
			}else{
				System.out.println("Not Prime Number ");
			}
		}
		
	}

}