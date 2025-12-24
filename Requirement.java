import java.util.Scanner;

public class Requirement{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		int one =0, two = 0; 	
		int a, b;	
		int temp; int num =0;
		int rem;int rev = 0;
		int ch; 
		do{
		System.out.println("Enter Your choice :");
		ch = sc.nextInt();
		switch(ch){
			case 1:
					System.out.println("With Temp variable : ");
					System.out.println("Enter value of 1 and 2 : ");
					one = sc.nextInt();
					two = sc.nextInt();					
					System.out.println(" value num1 "+one+" and two "+two);	
					temp = one;
					one = two;
					two = temp;
					break;			
			case 2:
					System.out.println("Enter Number You want to reverse");
					num = sc.nextInt(); 
					while(num>0){
						rem = num%10;
						rev = rev*10+rem;
						num = num/10;
					}
					break;
			case 3:
				System.out.println("Result");
				System.out.println("After Swapping 1 is " +one+ " 2 is " +two);
				System.out.println("Reverse Num is "+rev);
				break;

			default:
					System.out.println("INVALID !!!");	

		}
	}while(ch!=3);
		
		
		

		
	}
}